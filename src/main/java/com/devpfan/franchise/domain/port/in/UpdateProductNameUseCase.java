package com.devpfan.franchise.domain.port.in;

import com.devpfan.franchise.domain.model.Product;
import reactor.core.publisher.Mono;

public interface UpdateProductNameUseCase {

    Mono<Product> updateName(Long productId, String name);
}
