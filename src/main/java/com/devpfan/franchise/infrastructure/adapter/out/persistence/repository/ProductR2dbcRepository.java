package com.devpfan.franchise.infrastructure.adapter.out.persistence.repository;

import com.devpfan.franchise.infrastructure.adapter.out.persistence.entity.ProductEntity;
import org.springframework.data.r2dbc.repository.R2dbcRepository;
import reactor.core.publisher.Mono;

/**
 * Repositorio reactivo R2DBC para la entidad {@link ProductEntity}.
 */
public interface ProductR2dbcRepository extends R2dbcRepository<ProductEntity, Long> {

    Mono<ProductEntity> findByIdAndBranchId(Long id, Long branchId);

    Mono<Boolean> existsByBranchIdAndName(Long branchId, String name);
}
