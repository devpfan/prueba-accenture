package com.devpfan.franchise.application.usecase;

import com.devpfan.franchise.domain.exception.DuplicateResourceException;
import com.devpfan.franchise.domain.exception.InvalidOperationException;
import com.devpfan.franchise.domain.model.Franchise;
import com.devpfan.franchise.domain.port.in.CreateFranchiseUseCase;
import com.devpfan.franchise.domain.port.out.FranchiseRepositoryPort;
import reactor.core.publisher.Mono;

/**
 * Servicio de aplicación reactivo para la creación de franquicias.
 */
public class CreateFranchiseService implements CreateFranchiseUseCase {

    private final FranchiseRepositoryPort franchiseRepositoryPort;

    public CreateFranchiseService(FranchiseRepositoryPort franchiseRepositoryPort) {
        this.franchiseRepositoryPort = franchiseRepositoryPort;
    }

    @Override
    public Mono<Franchise> create(String name) {
        if (name == null || name.isBlank()) {
            return Mono.error(new InvalidOperationException("El nombre de la franquicia es obligatorio"));
        }
        String normalizedName = name.trim();
        return franchiseRepositoryPort.existsByName(normalizedName)
                .flatMap(exists -> Boolean.TRUE.equals(exists)
                        ? Mono.error(new DuplicateResourceException(
                                "Ya existe una franquicia con el nombre: " + normalizedName))
                        : franchiseRepositoryPort.save(new Franchise(null, normalizedName)));
    }
}
