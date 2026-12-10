package com.devpfan.franchise.application.usecase;

import com.devpfan.franchise.domain.exception.DuplicateResourceException;
import com.devpfan.franchise.domain.exception.InvalidOperationException;
import com.devpfan.franchise.domain.exception.ResourceNotFoundException;
import com.devpfan.franchise.domain.model.Product;
import com.devpfan.franchise.domain.port.in.AddProductToBranchUseCase;
import com.devpfan.franchise.domain.port.out.BranchRepositoryPort;
import com.devpfan.franchise.domain.port.out.ProductRepositoryPort;
import reactor.core.publisher.Mono;

/**
 * Servicio de aplicación reactivo para agregar productos a una sucursal.
 */
public class AddProductToBranchService implements AddProductToBranchUseCase {

    private final BranchRepositoryPort branchRepositoryPort;
    private final ProductRepositoryPort productRepositoryPort;

    public AddProductToBranchService(
            BranchRepositoryPort branchRepositoryPort,
            ProductRepositoryPort productRepositoryPort) {
        this.branchRepositoryPort = branchRepositoryPort;
        this.productRepositoryPort = productRepositoryPort;
    }

    @Override
    public Mono<Product> addProduct(Long branchId, String name, Integer stock) {
        if (branchId == null) {
            return Mono.error(new InvalidOperationException("El identificador de la sucursal es obligatorio"));
        }
        if (name == null || name.isBlank()) {
            return Mono.error(new InvalidOperationException("El nombre del producto es obligatorio"));
        }
        if (stock == null || stock < 0) {
            return Mono.error(new InvalidOperationException("El stock del producto debe ser mayor o igual a 0"));
        }
        String normalizedName = name.trim();
        return branchRepositoryPort.existsById(branchId)
                .flatMap(branchExists -> Boolean.FALSE.equals(branchExists)
                        ? Mono.error(new ResourceNotFoundException("Sucursal no encontrada con id: " + branchId))
                        : productRepositoryPort.existsByBranchIdAndName(branchId, normalizedName))
                .flatMap(productExists -> Boolean.TRUE.equals(productExists)
                        ? Mono.error(new DuplicateResourceException(
                                "Ya existe un producto con el nombre '" + normalizedName
                                        + "' en la sucursal " + branchId))
                        : productRepositoryPort.save(new Product(null, normalizedName, stock, branchId)));
    }
}
