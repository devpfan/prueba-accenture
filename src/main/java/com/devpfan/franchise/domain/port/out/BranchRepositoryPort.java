package com.devpfan.franchise.domain.port.out;

import com.devpfan.franchise.domain.model.Branch;
import reactor.core.publisher.Mono;

/**
 * Puerto de salida para la persistencia de sucursales.
 */
public interface BranchRepositoryPort {

    Mono<Branch> save(Branch branch);

    Mono<Branch> findById(Long id);

    Mono<Boolean> existsById(Long id);

    Mono<Boolean> existsByFranchiseIdAndName(Long franchiseId, String name);
}
