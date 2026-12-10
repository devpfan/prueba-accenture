package com.devpfan.franchise.infrastructure.adapter.out.persistence.repository;

import com.devpfan.franchise.infrastructure.adapter.out.persistence.entity.ProductEntity;
import com.devpfan.franchise.domain.model.MaxStockProduct;
import org.springframework.data.r2dbc.repository.Query;
import org.springframework.data.r2dbc.repository.R2dbcRepository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

/**
 * Repositorio reactivo R2DBC para la entidad {@link ProductEntity}.
 */
public interface ProductR2dbcRepository extends R2dbcRepository<ProductEntity, Long> {

    Mono<ProductEntity> findByIdAndBranchId(Long id, Long branchId);

    Mono<Boolean> existsByBranchIdAndName(Long branchId, String name);

    @Query("""
            SELECT p.id AS product_id,
                   p.name AS product_name,
                   p.stock AS stock,
                   b.id AS branch_id,
                   b.name AS branch_name
            FROM branches b
            JOIN products p ON p.branch_id = b.id
            WHERE b.franchise_id = :franchiseId
              AND p.id = (
                  SELECT p2.id
                  FROM products p2
                  WHERE p2.branch_id = b.id
                  ORDER BY p2.stock DESC, p2.id ASC
                  LIMIT 1
              )
            ORDER BY b.id ASC
            """)
    Flux<MaxStockProduct> findMaxStockProductsByFranchiseId(Long franchiseId);
}
