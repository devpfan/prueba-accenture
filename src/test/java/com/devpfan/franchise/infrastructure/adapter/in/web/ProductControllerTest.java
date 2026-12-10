package com.devpfan.franchise.infrastructure.adapter.in.web;

import com.devpfan.franchise.domain.model.Product;
import com.devpfan.franchise.domain.port.in.UpdateProductNameUseCase;
import com.devpfan.franchise.domain.port.in.UpdateProductStockUseCase;
import com.devpfan.franchise.infrastructure.config.UseCaseConfig;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webflux.test.autoconfigure.WebFluxTest;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.FilterType;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.reactive.server.WebTestClient;
import reactor.core.publisher.Mono;

import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

@WebFluxTest(
        controllers = ProductController.class,
        excludeFilters = @ComponentScan.Filter(
                type = FilterType.ASSIGNABLE_TYPE,
                classes = UseCaseConfig.class))
class ProductControllerTest {

    @Autowired
    private WebTestClient webTestClient;

    @MockitoBean
    private UpdateProductStockUseCase updateProductStockUseCase;

    @MockitoBean
    private UpdateProductNameUseCase updateProductNameUseCase;

    @Test
    void updateProductNameShouldReturnUpdatedProduct() {
        when(updateProductNameUseCase.updateName(3L, "Producto Renovado"))
                .thenReturn(Mono.just(new Product(3L, "Producto Renovado", 42, 2L)));

        webTestClient.patch()
                .uri("/api/v1/products/3/name")
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue("""
                        {
                          "name": "Producto Renovado"
                        }
                        """)
                .exchange()
                .expectStatus().isOk()
                .expectBody()
                .jsonPath("$.id").isEqualTo(3)
                .jsonPath("$.name").isEqualTo("Producto Renovado")
                .jsonPath("$.stock").isEqualTo(42)
                .jsonPath("$.branchId").isEqualTo(2);
    }

    @Test
    void updateProductNameShouldRejectBlankName() {
        webTestClient.patch()
                .uri("/api/v1/products/3/name")
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue("""
                        {
                          "name": "   "
                        }
                        """)
                .exchange()
                .expectStatus().isBadRequest();

        verifyNoInteractions(updateProductNameUseCase);
    }
}
