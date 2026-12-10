package com.devpfan.franchise.domain.port.out;

import com.devpfan.franchise.domain.model.Franchise;
import reactor.core.publisher.Mono;

/**
 * Puerto de salida para la persistencia de franquicias.
 */
public interface FranchiseRepositoryPort {

    Mono<Franchise> save(Franchise franchise);

    Mono<Franchise> findById(Long id);

    Mono<Boolean> existsByName(String name);

    Mono<Boolean> existsById(Long id);
}
