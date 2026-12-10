package com.devpfan.franchise.infrastructure.adapter.in.web;

import com.devpfan.franchise.domain.port.in.UpdateProductStockUseCase;
import com.devpfan.franchise.infrastructure.adapter.in.web.dto.ProductResponse;
import com.devpfan.franchise.infrastructure.adapter.in.web.dto.UpdateProductStockRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

/**
 * Controlador REST reactivo para gestionar productos.
 */
@RestController
@RequestMapping("/api/v1/products")
@RequiredArgsConstructor
public class ProductController {

    private final UpdateProductStockUseCase updateProductStockUseCase;

    @PatchMapping("/{productId}/stock")
    public Mono<ResponseEntity<ProductResponse>> updateProductStock(
            @PathVariable Long productId,
            @Valid @RequestBody UpdateProductStockRequest request) {
        return updateProductStockUseCase.updateStock(productId, request.stock())
                .map(ProductResponse::from)
                .map(ResponseEntity::ok);
    }
}
