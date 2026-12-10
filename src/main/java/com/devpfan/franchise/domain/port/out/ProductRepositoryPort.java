package com.devpfan.franchise.domain.port.out;

import com.devpfan.franchise.domain.model.Product;
import com.devpfan.franchise.domain.model.MaxStockProduct;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

/**
 * Puerto de salida para la persistencia de productos.
 */
public interface ProductRepositoryPort {

    Mono<Product> save(Product product);

    Mono<Product> findById(Long id);

    Mono<Product> findByIdAndBranchId(Long id, Long branchId);

    Mono<Boolean> existsByBranchIdAndName(Long branchId, String name);

    Mono<Void> deleteById(Long id);

    Flux<MaxStockProduct> findMaxStockProductsByFranchiseId(Long franchiseId);
}
