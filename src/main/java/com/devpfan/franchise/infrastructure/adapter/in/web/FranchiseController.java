package com.devpfan.franchise.infrastructure.adapter.in.web;

import com.devpfan.franchise.domain.port.in.CreateFranchiseUseCase;
import com.devpfan.franchise.infrastructure.adapter.in.web.dto.CreateFranchiseRequest;
import com.devpfan.franchise.infrastructure.adapter.in.web.dto.FranchiseResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

/**
 * Controlador REST reactivo para gestionar franquicias.
 */
@RestController
@RequestMapping("/api/v1/franchises")
@RequiredArgsConstructor
public class FranchiseController {

    private final CreateFranchiseUseCase createFranchiseUseCase;

    @PostMapping
    public Mono<ResponseEntity<FranchiseResponse>> createFranchise(
            @Valid @RequestBody CreateFranchiseRequest request) {
        return createFranchiseUseCase.create(request.name())
                .map(FranchiseResponse::from)
                .map(response -> ResponseEntity.status(HttpStatus.CREATED).body(response));
    }
}
