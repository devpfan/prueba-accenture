package com.devpfan.franchise.infrastructure.adapter.out.persistence.repository;

import com.devpfan.franchise.infrastructure.adapter.out.persistence.entity.FranchiseEntity;
import org.springframework.data.r2dbc.repository.R2dbcRepository;
import reactor.core.publisher.Mono;

/**
 * Repositorio reactivo R2DBC para la entidad {@link FranchiseEntity}.
 */
public interface FranchiseR2dbcRepository extends R2dbcRepository<FranchiseEntity, Long> {

    Mono<Boolean> existsByName(String name);
}
