package com.devpfan.franchise.application.usecase;

import com.devpfan.franchise.domain.exception.InvalidOperationException;
import com.devpfan.franchise.domain.exception.ResourceNotFoundException;
import com.devpfan.franchise.domain.model.Product;
import com.devpfan.franchise.domain.port.in.UpdateProductNameUseCase;
import com.devpfan.franchise.domain.port.out.ProductRepositoryPort;
import reactor.core.publisher.Mono;

public class UpdateProductNameService implements UpdateProductNameUseCase {

    private final ProductRepositoryPort productRepositoryPort;

    public UpdateProductNameService(ProductRepositoryPort productRepositoryPort) {
        this.productRepositoryPort = productRepositoryPort;
    }

    @Override
    public Mono<Product> updateName(Long productId, String name) {
        if (productId == null) {
            return Mono.error(new InvalidOperationException("El identificador del producto es obligatorio"));
        }
        if (name == null || name.isBlank()) {
            return Mono.error(new InvalidOperationException("El nombre del producto es obligatorio"));
        }
        return productRepositoryPort.findById(productId)
                .switchIfEmpty(Mono.error(
                        new ResourceNotFoundException("Producto no encontrado con id: " + productId)))
                .flatMap(existing -> productRepositoryPort.save(
                        new Product(existing.id(), name.trim(), existing.stock(), existing.branchId())));
    }
}
