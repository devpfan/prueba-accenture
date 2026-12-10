package com.devpfan.franchise.application.usecase;

import com.devpfan.franchise.domain.exception.InvalidOperationException;
import com.devpfan.franchise.domain.exception.ResourceNotFoundException;
import com.devpfan.franchise.domain.model.Product;
import com.devpfan.franchise.domain.port.in.UpdateProductStockUseCase;
import com.devpfan.franchise.domain.port.out.ProductRepositoryPort;
import reactor.core.publisher.Mono;

/**
 * Servicio de aplicación reactivo para modificar el stock de un producto.
 */
public class UpdateProductStockService implements UpdateProductStockUseCase {

    private final ProductRepositoryPort productRepositoryPort;

    public UpdateProductStockService(ProductRepositoryPort productRepositoryPort) {
        this.productRepositoryPort = productRepositoryPort;
    }

    @Override
    public Mono<Product> updateStock(Long productId, Integer stock) {
        if (productId == null) {
            return Mono.error(new InvalidOperationException("El identificador del producto es obligatorio"));
        }
        if (stock == null || stock < 0) {
            return Mono.error(new InvalidOperationException("El stock del producto debe ser mayor o igual a 0"));
        }
        return productRepositoryPort.findById(productId)
                .switchIfEmpty(Mono.error(new ResourceNotFoundException("Producto no encontrado con id: " + productId)))
                .flatMap(existing -> productRepositoryPort.save(
                        new Product(existing.id(), existing.name(), stock, existing.branchId())));
    }
}
