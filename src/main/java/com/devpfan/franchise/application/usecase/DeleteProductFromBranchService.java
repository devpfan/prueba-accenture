package com.devpfan.franchise.application.usecase;

import com.devpfan.franchise.domain.exception.InvalidOperationException;
import com.devpfan.franchise.domain.exception.ResourceNotFoundException;
import com.devpfan.franchise.domain.port.in.DeleteProductFromBranchUseCase;
import com.devpfan.franchise.domain.port.out.BranchRepositoryPort;
import com.devpfan.franchise.domain.port.out.ProductRepositoryPort;
import reactor.core.publisher.Mono;

/**
 * Servicio de aplicación reactivo para eliminar productos de una sucursal.
 */
public class DeleteProductFromBranchService implements DeleteProductFromBranchUseCase {

    private final BranchRepositoryPort branchRepositoryPort;
    private final ProductRepositoryPort productRepositoryPort;

    public DeleteProductFromBranchService(
            BranchRepositoryPort branchRepositoryPort,
            ProductRepositoryPort productRepositoryPort) {
        this.branchRepositoryPort = branchRepositoryPort;
        this.productRepositoryPort = productRepositoryPort;
    }

    @Override
    public Mono<Void> deleteProduct(Long branchId, Long productId) {
        if (branchId == null || productId == null) {
            return Mono.error(new InvalidOperationException("Los identificadores de sucursal y producto son obligatorios"));
        }
        return branchRepositoryPort.existsById(branchId)
                .flatMap(branchExists -> Boolean.FALSE.equals(branchExists)
                        ? Mono.error(new ResourceNotFoundException("Sucursal no encontrada con id: " + branchId))
                        : productRepositoryPort.findByIdAndBranchId(productId, branchId)
                                .switchIfEmpty(Mono.error(new ResourceNotFoundException(
                                        "Producto no encontrado con id " + productId + " en la sucursal " + branchId))))
                .flatMap(product -> productRepositoryPort.deleteById(product.id()));
    }
}
