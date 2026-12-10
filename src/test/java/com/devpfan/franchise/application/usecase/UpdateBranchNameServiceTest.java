package com.devpfan.franchise.application.usecase;

import com.devpfan.franchise.domain.exception.InvalidOperationException;
import com.devpfan.franchise.domain.exception.ResourceNotFoundException;
import com.devpfan.franchise.domain.model.Branch;
import com.devpfan.franchise.domain.port.out.BranchRepositoryPort;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class UpdateBranchNameServiceTest {

    @Mock
    private BranchRepositoryPort branchRepositoryPort;

    @InjectMocks
    private UpdateBranchNameService updateBranchNameService;

    @Test
    void updateNameShouldTrimNameAndPreserveBranchRelations() {
        Branch existing = new Branch(2L, "Nombre anterior", 1L);
        Branch updated = new Branch(2L, "Nombre nuevo", 1L);
        when(branchRepositoryPort.findById(2L)).thenReturn(Mono.just(existing));
        when(branchRepositoryPort.save(updated)).thenReturn(Mono.just(updated));

        StepVerifier.create(updateBranchNameService.updateName(2L, "  Nombre nuevo  "))
                .expectNext(updated)
                .verifyComplete();

        verify(branchRepositoryPort).save(updated);
    }

    @Test
    void updateNameShouldReturnNotFoundWhenBranchDoesNotExist() {
        when(branchRepositoryPort.findById(99L)).thenReturn(Mono.empty());

        StepVerifier.create(updateBranchNameService.updateName(99L, "Nombre nuevo"))
                .expectError(ResourceNotFoundException.class)
                .verify();

        verify(branchRepositoryPort, never()).save(any());
    }

    @Test
    void updateNameShouldRejectBlankName() {
        StepVerifier.create(updateBranchNameService.updateName(2L, "  "))
                .expectError(InvalidOperationException.class)
                .verify();
    }
}
