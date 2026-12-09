package com.devpfan.franchise.application.usecase;

import com.devpfan.franchise.domain.exception.DuplicateResourceException;
import com.devpfan.franchise.domain.exception.InvalidOperationException;
import com.devpfan.franchise.domain.model.Franchise;
import com.devpfan.franchise.domain.port.out.FranchiseRepositoryPort;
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
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class CreateFranchiseServiceTest {

    @Mock
    private FranchiseRepositoryPort franchiseRepositoryPort;

    @InjectMocks
    private CreateFranchiseService createFranchiseService;

    @Test
    void createShouldTrimNameAndSaveWhenFranchiseDoesNotExist() {
        Franchise savedFranchise = new Franchise(1L, "Franquicia Norte");
        when(franchiseRepositoryPort.existsByName("Franquicia Norte")).thenReturn(Mono.just(false));
        when(franchiseRepositoryPort.save(new Franchise(null, "Franquicia Norte")))
                .thenReturn(Mono.just(savedFranchise));

        StepVerifier.create(createFranchiseService.create("  Franquicia Norte  "))
                .expectNext(savedFranchise)
                .verifyComplete();

        verify(franchiseRepositoryPort).existsByName("Franquicia Norte");
        verify(franchiseRepositoryPort).save(new Franchise(null, "Franquicia Norte"));
    }

    @Test
    void createShouldReturnErrorWhenFranchiseNameAlreadyExists() {
        when(franchiseRepositoryPort.existsByName("Franquicia Norte")).thenReturn(Mono.just(true));

        StepVerifier.create(createFranchiseService.create("Franquicia Norte"))
                .expectErrorMatches(error -> error instanceof DuplicateResourceException
                        && error.getMessage().contains("Franquicia Norte"))
                .verify();

        verify(franchiseRepositoryPort, never()).save(any());
    }

    @Test
    void createShouldReturnErrorWhenNameIsBlank() {
        StepVerifier.create(createFranchiseService.create("   "))
                .expectError(InvalidOperationException.class)
                .verify();

        verifyNoInteractions(franchiseRepositoryPort);
    }
}
