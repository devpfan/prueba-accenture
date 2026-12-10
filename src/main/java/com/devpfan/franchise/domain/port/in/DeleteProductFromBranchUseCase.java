package com.devpfan.franchise.domain.port.in;

import reactor.core.publisher.Mono;

/**
 * Caso de uso para eliminar un producto perteneciente a una sucursal.
 */
public interface DeleteProductFromBranchUseCase {

    Mono<Void> deleteProduct(Long branchId, Long productId);
}
