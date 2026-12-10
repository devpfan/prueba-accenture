package com.devpfan.franchise.application.usecase;

import com.devpfan.franchise.domain.exception.DuplicateResourceException;
import com.devpfan.franchise.domain.exception.InvalidOperationException;
import com.devpfan.franchise.domain.exception.ResourceNotFoundException;
import com.devpfan.franchise.domain.model.Branch;
import com.devpfan.franchise.domain.port.in.AddBranchToFranchiseUseCase;
import com.devpfan.franchise.domain.port.out.BranchRepositoryPort;
import com.devpfan.franchise.domain.port.out.FranchiseRepositoryPort;
import reactor.core.publisher.Mono;

/**
 * Servicio de aplicación reactivo para agregar sucursales a una franquicia.
 */
public class AddBranchToFranchiseService implements AddBranchToFranchiseUseCase {

    private final FranchiseRepositoryPort franchiseRepositoryPort;
    private final BranchRepositoryPort branchRepositoryPort;

    public AddBranchToFranchiseService(
            FranchiseRepositoryPort franchiseRepositoryPort,
            BranchRepositoryPort branchRepositoryPort) {
        this.franchiseRepositoryPort = franchiseRepositoryPort;
        this.branchRepositoryPort = branchRepositoryPort;
    }

    @Override
    public Mono<Branch> addBranch(Long franchiseId, String name) {
        if (franchiseId == null) {
            return Mono.error(new InvalidOperationException("El identificador de la franquicia es obligatorio"));
        }
        if (name == null || name.isBlank()) {
            return Mono.error(new InvalidOperationException("El nombre de la sucursal es obligatorio"));
        }
        String normalizedName = name.trim();
        return franchiseRepositoryPort.existsById(franchiseId)
                .flatMap(franchiseExists -> Boolean.FALSE.equals(franchiseExists)
                        ? Mono.error(new ResourceNotFoundException("Franquicia no encontrada con id: " + franchiseId))
                        : branchRepositoryPort.existsByFranchiseIdAndName(franchiseId, normalizedName))
                .flatMap(branchExists -> Boolean.TRUE.equals(branchExists)
                        ? Mono.error(new DuplicateResourceException(
                                "Ya existe una sucursal con el nombre '" + normalizedName
                                        + "' en la franquicia " + franchiseId))
                        : branchRepositoryPort.save(new Branch(null, normalizedName, franchiseId)));
    }
}
