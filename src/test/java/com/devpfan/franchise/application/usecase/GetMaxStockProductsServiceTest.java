package com.devpfan.franchise.application.usecase;

import com.devpfan.franchise.domain.exception.InvalidOperationException;
import com.devpfan.franchise.domain.exception.ResourceNotFoundException;
import com.devpfan.franchise.domain.model.MaxStockProduct;
import com.devpfan.franchise.domain.port.out.FranchiseRepositoryPort;
import com.devpfan.franchise.domain.port.out.ProductRepositoryPort;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class GetMaxStockProductsServiceTest {

    @Mock
    private FranchiseRepositoryPort franchiseRepositoryPort;

    @Mock
    private ProductRepositoryPort productRepositoryPort;

    @InjectMocks
    private GetMaxStockProductsService getMaxStockProductsService;

    @Test
    void getMaxStockProductsShouldReturnResultsWhenFranchiseExists() {
        MaxStockProduct north = new MaxStockProduct(
                10L, "Producto Norte", 25, 2L, "Sucursal Norte");
        MaxStockProduct south = new MaxStockProduct(
                20L, "Producto Sur", 18, 3L, "Sucursal Sur");
        when(franchiseRepositoryPort.existsById(1L)).thenReturn(Mono.just(true));
        when(productRepositoryPort.findMaxStockProductsByFranchiseId(1L))
                .thenReturn(Flux.just(north, south));

        StepVerifier.create(getMaxStockProductsService.getMaxStockProducts(1L))
                .expectNext(north, south)
                .verifyComplete();

        verify(franchiseRepositoryPort).existsById(1L);
        verify(productRepositoryPort).findMaxStockProductsByFranchiseId(1L);
    }

    @Test
    void getMaxStockProductsShouldReturnNotFoundWhenFranchiseDoesNotExist() {
        when(franchiseRepositoryPort.existsById(99L)).thenReturn(Mono.just(false));

        StepVerifier.create(getMaxStockProductsService.getMaxStockProducts(99L))
                .expectErrorMatches(error -> error instanceof ResourceNotFoundException
                        && error.getMessage().contains("99"))
                .verify();

        verify(productRepositoryPort, never()).findMaxStockProductsByFranchiseId(99L);
    }

    @Test
    void getMaxStockProductsShouldReturnInvalidOperationWhenIdIsNull() {
        StepVerifier.create(getMaxStockProductsService.getMaxStockProducts(null))
                .expectError(InvalidOperationException.class)
                .verify();

        verifyNoInteractions(franchiseRepositoryPort, productRepositoryPort);
    }

    @Test
    void getMaxStockProductsShouldCompleteEmptyWhenFranchiseHasNoBranchesOrProducts() {
        when(franchiseRepositoryPort.existsById(1L)).thenReturn(Mono.just(true));
        when(productRepositoryPort.findMaxStockProductsByFranchiseId(1L))
                .thenReturn(Flux.empty());

        StepVerifier.create(getMaxStockProductsService.getMaxStockProducts(1L))
                .verifyComplete();

        verify(productRepositoryPort).findMaxStockProductsByFranchiseId(1L);
    }
}
