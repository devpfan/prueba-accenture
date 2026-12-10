package com.devpfan.franchise.application.usecase;

import com.devpfan.franchise.domain.exception.InvalidOperationException;
import com.devpfan.franchise.domain.exception.ResourceNotFoundException;
import com.devpfan.franchise.domain.model.Branch;
import com.devpfan.franchise.domain.port.in.UpdateBranchNameUseCase;
import com.devpfan.franchise.domain.port.out.BranchRepositoryPort;
import reactor.core.publisher.Mono;

public class UpdateBranchNameService implements UpdateBranchNameUseCase {

    private final BranchRepositoryPort branchRepositoryPort;

    public UpdateBranchNameService(BranchRepositoryPort branchRepositoryPort) {
        this.branchRepositoryPort = branchRepositoryPort;
    }

    @Override
    public Mono<Branch> updateName(Long branchId, String name) {
        if (branchId == null) {
            return Mono.error(new InvalidOperationException("El identificador de la sucursal es obligatorio"));
        }
        if (name == null || name.isBlank()) {
            return Mono.error(new InvalidOperationException("El nombre de la sucursal es obligatorio"));
        }
        return branchRepositoryPort.findById(branchId)
                .switchIfEmpty(Mono.error(
                        new ResourceNotFoundException("Sucursal no encontrada con id: " + branchId)))
                .flatMap(existing -> branchRepositoryPort.save(
                        new Branch(existing.id(), name.trim(), existing.franchiseId())));
    }
}
