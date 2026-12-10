package com.devpfan.franchise.application.usecase;

import com.devpfan.franchise.domain.exception.InvalidOperationException;
import com.devpfan.franchise.domain.exception.ResourceNotFoundException;
import com.devpfan.franchise.domain.model.Product;
import com.devpfan.franchise.domain.port.out.ProductRepositoryPort;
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
class UpdateProductNameServiceTest {

    @Mock
    private ProductRepositoryPort productRepositoryPort;

    @InjectMocks
    private UpdateProductNameService updateProductNameService;

    @Test
    void updateNameShouldTrimNameAndPreserveProductFields() {
        Product existing = new Product(3L, "Nombre anterior", 42, 2L);
        Product updated = new Product(3L, "Nombre nuevo", 42, 2L);
        when(productRepositoryPort.findById(3L)).thenReturn(Mono.just(existing));
        when(productRepositoryPort.save(updated)).thenReturn(Mono.just(updated));

        StepVerifier.create(updateProductNameService.updateName(3L, "  Nombre nuevo  "))
                .expectNext(updated)
                .verifyComplete();

        verify(productRepositoryPort).save(updated);
    }

    @Test
    void updateNameShouldReturnNotFoundWhenProductDoesNotExist() {
        when(productRepositoryPort.findById(99L)).thenReturn(Mono.empty());

        StepVerifier.create(updateProductNameService.updateName(99L, "Nombre nuevo"))
                .expectError(ResourceNotFoundException.class)
                .verify();

        verify(productRepositoryPort, never()).save(any());
    }

    @Test
    void updateNameShouldRejectBlankName() {
        StepVerifier.create(updateProductNameService.updateName(3L, "  "))
                .expectError(InvalidOperationException.class)
                .verify();
    }
}
