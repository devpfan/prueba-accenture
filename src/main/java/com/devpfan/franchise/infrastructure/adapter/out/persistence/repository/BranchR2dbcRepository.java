package com.devpfan.franchise.infrastructure.adapter.out.persistence.repository;

import com.devpfan.franchise.infrastructure.adapter.out.persistence.entity.BranchEntity;
import org.springframework.data.r2dbc.repository.R2dbcRepository;
import reactor.core.publisher.Mono;

/**
 * Repositorio reactivo R2DBC para la entidad {@link BranchEntity}.
 */
public interface BranchR2dbcRepository extends R2dbcRepository<BranchEntity, Long> {

    Mono<Boolean> existsByFranchiseIdAndName(Long franchiseId, String name);
}
