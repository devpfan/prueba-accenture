package com.devpfan.franchise.domain.port.in;

import com.devpfan.franchise.domain.model.MaxStockProduct;
import reactor.core.publisher.Flux;

public interface GetMaxStockProductsUseCase {

    Flux<MaxStockProduct> getMaxStockProducts(Long franchiseId);
}
