package com.devpfan.franchise.infrastructure.adapter.in.web;

import com.devpfan.franchise.domain.port.in.UpdateProductStockUseCase;
import com.devpfan.franchise.domain.port.in.UpdateProductNameUseCase;
import com.devpfan.franchise.infrastructure.adapter.in.web.dto.ProductResponse;
import com.devpfan.franchise.infrastructure.adapter.in.web.dto.UpdateNameRequest;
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
    private final UpdateProductNameUseCase updateProductNameUseCase;

    @PatchMapping("/{productId}/stock")
    public Mono<ResponseEntity<ProductResponse>> updateProductStock(
            @PathVariable Long productId,
            @Valid @RequestBody UpdateProductStockRequest request) {
        return updateProductStockUseCase.updateStock(productId, request.stock())
                .map(ProductResponse::from)
                .map(ResponseEntity::ok);
    }

    @PatchMapping("/{productId}/name")
    public Mono<ResponseEntity<ProductResponse>> updateProductName(
            @PathVariable Long productId,
            @Valid @RequestBody UpdateNameRequest request) {
        return updateProductNameUseCase.updateName(productId, request.name())
                .map(ProductResponse::from)
                .map(ResponseEntity::ok);
    }
}
