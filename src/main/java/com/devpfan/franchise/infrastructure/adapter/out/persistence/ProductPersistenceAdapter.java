package com.devpfan.franchise.infrastructure.adapter.out.persistence;

import com.devpfan.franchise.domain.model.Product;
import com.devpfan.franchise.domain.model.MaxStockProduct;
import com.devpfan.franchise.domain.port.out.ProductRepositoryPort;
import com.devpfan.franchise.infrastructure.adapter.out.persistence.mapper.ProductPersistenceMapper;
import com.devpfan.franchise.infrastructure.adapter.out.persistence.repository.ProductR2dbcRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

/**
 * Adaptador de persistencia R2DBC que implementa {@link ProductRepositoryPort}.
 */
@Repository
@RequiredArgsConstructor
public class ProductPersistenceAdapter implements ProductRepositoryPort {

    private final ProductR2dbcRepository productR2dbcRepository;

    @Override
    public Mono<Product> save(Product product) {
        return productR2dbcRepository.save(ProductPersistenceMapper.toEntity(product))
                .map(ProductPersistenceMapper::toDomain);
    }

    @Override
    public Mono<Product> findById(Long id) {
        return productR2dbcRepository.findById(id)
                .map(ProductPersistenceMapper::toDomain);
    }

    @Override
    public Mono<Product> findByIdAndBranchId(Long id, Long branchId) {
        return productR2dbcRepository.findByIdAndBranchId(id, branchId)
                .map(ProductPersistenceMapper::toDomain);
    }

    @Override
    public Mono<Boolean> existsByBranchIdAndName(Long branchId, String name) {
        return productR2dbcRepository.existsByBranchIdAndName(branchId, name);
    }

    @Override
    public Mono<Void> deleteById(Long id) {
        return productR2dbcRepository.deleteById(id);
    }

    @Override
    public Flux<MaxStockProduct> findMaxStockProductsByFranchiseId(Long franchiseId) {
        return productR2dbcRepository.findMaxStockProductsByFranchiseId(franchiseId);
    }
}
