package com.devpfan.franchise.infrastructure.adapter.in.web;

import com.devpfan.franchise.domain.port.in.AddBranchToFranchiseUseCase;
import com.devpfan.franchise.domain.port.in.CreateFranchiseUseCase;
import com.devpfan.franchise.domain.port.in.GetMaxStockProductsUseCase;
import com.devpfan.franchise.domain.port.in.UpdateFranchiseNameUseCase;
import com.devpfan.franchise.infrastructure.adapter.in.web.dto.BranchResponse;
import com.devpfan.franchise.infrastructure.adapter.in.web.dto.CreateBranchRequest;
import com.devpfan.franchise.infrastructure.adapter.in.web.dto.CreateFranchiseRequest;
import com.devpfan.franchise.infrastructure.adapter.in.web.dto.FranchiseResponse;
import com.devpfan.franchise.infrastructure.adapter.in.web.dto.MaxStockProductResponse;
import com.devpfan.franchise.infrastructure.adapter.in.web.dto.UpdateNameRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import reactor.core.publisher.Mono;
import reactor.core.publisher.Flux;

/**
 * Controlador REST reactivo para gestionar franquicias.
 */
@RestController
@RequestMapping("/api/v1/franchises")
@RequiredArgsConstructor
public class FranchiseController {

    private final CreateFranchiseUseCase createFranchiseUseCase;
    private final AddBranchToFranchiseUseCase addBranchToFranchiseUseCase;
    private final GetMaxStockProductsUseCase getMaxStockProductsUseCase;
    private final UpdateFranchiseNameUseCase updateFranchiseNameUseCase;

    @PostMapping
    public Mono<ResponseEntity<FranchiseResponse>> createFranchise(
            @Valid @RequestBody CreateFranchiseRequest request) {
        return createFranchiseUseCase.create(request.name())
                .map(FranchiseResponse::from)
                .map(response -> ResponseEntity.status(HttpStatus.CREATED).body(response));
    }

    @PostMapping("/{franchiseId}/branches")
    public Mono<ResponseEntity<BranchResponse>> addBranchToFranchise(
            @PathVariable Long franchiseId,
            @Valid @RequestBody CreateBranchRequest request) {
        return addBranchToFranchiseUseCase.addBranch(franchiseId, request.name())
                .map(BranchResponse::from)
                .map(response -> ResponseEntity.status(HttpStatus.CREATED).body(response));
    }

    @GetMapping("/{franchiseId}/max-stock-products")
    public Flux<MaxStockProductResponse> getMaxStockProducts(@PathVariable Long franchiseId) {
        return getMaxStockProductsUseCase.getMaxStockProducts(franchiseId)
                .map(MaxStockProductResponse::from);
    }

    @PatchMapping("/{franchiseId}/name")
    public Mono<ResponseEntity<FranchiseResponse>> updateFranchiseName(
            @PathVariable Long franchiseId,
            @Valid @RequestBody UpdateNameRequest request) {
        return updateFranchiseNameUseCase.updateName(franchiseId, request.name())
                .map(FranchiseResponse::from)
                .map(ResponseEntity::ok);
    }
}
