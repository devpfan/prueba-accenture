package com.devpfan.franchise.infrastructure.adapter.in.web;

import com.devpfan.franchise.domain.port.in.AddProductToBranchUseCase;
import com.devpfan.franchise.domain.port.in.DeleteProductFromBranchUseCase;
import com.devpfan.franchise.domain.port.in.UpdateBranchNameUseCase;
import com.devpfan.franchise.infrastructure.adapter.in.web.dto.BranchResponse;
import com.devpfan.franchise.infrastructure.adapter.in.web.dto.CreateProductRequest;
import com.devpfan.franchise.infrastructure.adapter.in.web.dto.ProductResponse;
import com.devpfan.franchise.infrastructure.adapter.in.web.dto.UpdateNameRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

/**
 * Controlador REST reactivo para gestionar productos dentro de una sucursal.
 */
@RestController
@RequestMapping("/api/v1/branches")
@RequiredArgsConstructor
public class BranchController {

    private final AddProductToBranchUseCase addProductToBranchUseCase;
    private final DeleteProductFromBranchUseCase deleteProductFromBranchUseCase;
    private final UpdateBranchNameUseCase updateBranchNameUseCase;

    @PostMapping("/{branchId}/products")
    public Mono<ResponseEntity<ProductResponse>> addProductToBranch(
            @PathVariable Long branchId,
            @Valid @RequestBody CreateProductRequest request) {
        return addProductToBranchUseCase.addProduct(branchId, request.name(), request.stock())
                .map(ProductResponse::from)
                .map(response -> ResponseEntity.status(HttpStatus.CREATED).body(response));
    }

    @DeleteMapping("/{branchId}/products/{productId}")
    public Mono<ResponseEntity<Void>> deleteProductFromBranch(
            @PathVariable Long branchId,
            @PathVariable Long productId) {
        return deleteProductFromBranchUseCase.deleteProduct(branchId, productId)
                .then(Mono.just(ResponseEntity.noContent().build()));
    }

    @PatchMapping("/{branchId}/name")
    public Mono<ResponseEntity<BranchResponse>> updateBranchName(
            @PathVariable Long branchId,
            @Valid @RequestBody UpdateNameRequest request) {
        return updateBranchNameUseCase.updateName(branchId, request.name())
                .map(BranchResponse::from)
                .map(ResponseEntity::ok);
    }
}
