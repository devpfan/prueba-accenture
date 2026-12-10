package com.devpfan.franchise.application.usecase;

import com.devpfan.franchise.domain.exception.InvalidOperationException;
import com.devpfan.franchise.domain.exception.ResourceNotFoundException;
import com.devpfan.franchise.domain.model.MaxStockProduct;
import com.devpfan.franchise.domain.port.in.GetMaxStockProductsUseCase;
import com.devpfan.franchise.domain.port.out.FranchiseRepositoryPort;
import com.devpfan.franchise.domain.port.out.ProductRepositoryPort;
import reactor.core.publisher.Flux;

public class GetMaxStockProductsService implements GetMaxStockProductsUseCase {

    private final FranchiseRepositoryPort franchiseRepositoryPort;
    private final ProductRepositoryPort productRepositoryPort;

    public GetMaxStockProductsService(
            FranchiseRepositoryPort franchiseRepositoryPort,
            ProductRepositoryPort productRepositoryPort) {
        this.franchiseRepositoryPort = franchiseRepositoryPort;
        this.productRepositoryPort = productRepositoryPort;
    }

    @Override
    public Flux<MaxStockProduct> getMaxStockProducts(Long franchiseId) {
        if (franchiseId == null) {
            return Flux.error(new InvalidOperationException("El identificador de la franquicia es obligatorio"));
        }
        return franchiseRepositoryPort.existsById(franchiseId)
                .flatMapMany(exists -> Boolean.TRUE.equals(exists)
                        ? productRepositoryPort.findMaxStockProductsByFranchiseId(franchiseId)
                        : Flux.error(new ResourceNotFoundException(
                                "Franquicia no encontrada con id: " + franchiseId)));
    }
}
