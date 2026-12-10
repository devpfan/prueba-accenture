package com.devpfan.franchise.application.usecase;

import com.devpfan.franchise.domain.exception.InvalidOperationException;
import com.devpfan.franchise.domain.exception.ResourceNotFoundException;
import com.devpfan.franchise.domain.model.Franchise;
import com.devpfan.franchise.domain.port.out.FranchiseRepositoryPort;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class UpdateFranchiseNameServiceTest {

    @Mock
    private FranchiseRepositoryPort franchiseRepositoryPort;

    @InjectMocks
    private UpdateFranchiseNameService updateFranchiseNameService;

    @Test
    void updateNameShouldTrimNameAndPreserveId() {
        Franchise existing = new Franchise(1L, "Nombre anterior");
        Franchise updated = new Franchise(1L, "Nombre nuevo");
        when(franchiseRepositoryPort.findById(1L)).thenReturn(Mono.just(existing));
        when(franchiseRepositoryPort.save(updated)).thenReturn(Mono.just(updated));

        StepVerifier.create(updateFranchiseNameService.updateName(1L, "  Nombre nuevo  "))
                .expectNext(updated)
                .verifyComplete();

        verify(franchiseRepositoryPort).save(updated);
    }

    @Test
    void updateNameShouldReturnNotFoundWhenFranchiseDoesNotExist() {
        when(franchiseRepositoryPort.findById(99L)).thenReturn(Mono.empty());

        StepVerifier.create(updateFranchiseNameService.updateName(99L, "Nombre nuevo"))
                .expectError(ResourceNotFoundException.class)
                .verify();

        verify(franchiseRepositoryPort, never()).save(org.mockito.ArgumentMatchers.any());
    }

    @Test
    void updateNameShouldRejectBlankName() {
        StepVerifier.create(updateFranchiseNameService.updateName(1L, "  "))
                .expectError(InvalidOperationException.class)
                .verify();
    }
}
