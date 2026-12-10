package com.devpfan.franchise.application.usecase;

import com.devpfan.franchise.domain.exception.InvalidOperationException;
import com.devpfan.franchise.domain.exception.ResourceNotFoundException;
import com.devpfan.franchise.domain.model.Franchise;
import com.devpfan.franchise.domain.port.in.UpdateFranchiseNameUseCase;
import com.devpfan.franchise.domain.port.out.FranchiseRepositoryPort;
import reactor.core.publisher.Mono;

public class UpdateFranchiseNameService implements UpdateFranchiseNameUseCase {

    private final FranchiseRepositoryPort franchiseRepositoryPort;

    public UpdateFranchiseNameService(FranchiseRepositoryPort franchiseRepositoryPort) {
        this.franchiseRepositoryPort = franchiseRepositoryPort;
    }

    @Override
    public Mono<Franchise> updateName(Long franchiseId, String name) {
        if (franchiseId == null) {
            return Mono.error(new InvalidOperationException("El identificador de la franquicia es obligatorio"));
        }
        if (name == null || name.isBlank()) {
            return Mono.error(new InvalidOperationException("El nombre de la franquicia es obligatorio"));
        }
        return franchiseRepositoryPort.findById(franchiseId)
                .switchIfEmpty(Mono.error(
                        new ResourceNotFoundException("Franquicia no encontrada con id: " + franchiseId)))
                .flatMap(existing -> franchiseRepositoryPort.save(
                        new Franchise(existing.id(), name.trim())));
    }
}
