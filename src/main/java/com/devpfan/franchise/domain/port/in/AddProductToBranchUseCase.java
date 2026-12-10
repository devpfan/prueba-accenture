package com.devpfan.franchise.domain.port.in;

import com.devpfan.franchise.domain.model.Product;
import reactor.core.publisher.Mono;

/**
 * Caso de uso para agregar un producto a una sucursal existente.
 */
public interface AddProductToBranchUseCase {

    Mono<Product> addProduct(Long branchId, String name, Integer stock);
}
