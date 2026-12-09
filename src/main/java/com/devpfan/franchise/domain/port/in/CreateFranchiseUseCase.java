package com.devpfan.franchise.domain.port.in;

import com.devpfan.franchise.domain.model.Franchise;
import reactor.core.publisher.Mono;

/**
 * Caso de uso para registrar una nueva franquicia.
 */
public interface CreateFranchiseUseCase {

    Mono<Franchise> create(String name);
}
