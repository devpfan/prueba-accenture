package com.devpfan.franchise.domain.port.in;

import com.devpfan.franchise.domain.model.Product;
import reactor.core.publisher.Mono;

/**
 * Caso de uso para actualizar la cantidad de stock de un producto.
 */
public interface UpdateProductStockUseCase {

    Mono<Product> updateStock(Long productId, Integer stock);
}
