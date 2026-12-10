package com.devpfan.franchise.infrastructure.adapter.in.web;

import com.devpfan.franchise.domain.model.Branch;
import com.devpfan.franchise.domain.port.in.AddProductToBranchUseCase;
import com.devpfan.franchise.domain.port.in.DeleteProductFromBranchUseCase;
import com.devpfan.franchise.domain.port.in.UpdateBranchNameUseCase;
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
        controllers = BranchController.class,
        excludeFilters = @ComponentScan.Filter(
                type = FilterType.ASSIGNABLE_TYPE,
                classes = UseCaseConfig.class))
class BranchControllerTest {

    @Autowired
    private WebTestClient webTestClient;

    @MockitoBean
    private AddProductToBranchUseCase addProductToBranchUseCase;

    @MockitoBean
    private DeleteProductFromBranchUseCase deleteProductFromBranchUseCase;

    @MockitoBean
    private UpdateBranchNameUseCase updateBranchNameUseCase;

    @Test
    void updateBranchNameShouldReturnUpdatedBranch() {
        when(updateBranchNameUseCase.updateName(2L, "Sucursal Renovada"))
                .thenReturn(Mono.just(new Branch(2L, "Sucursal Renovada", 1L)));

        webTestClient.patch()
                .uri("/api/v1/branches/2/name")
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue("""
                        {
                          "name": "Sucursal Renovada"
                        }
                        """)
                .exchange()
                .expectStatus().isOk()
                .expectBody()
                .jsonPath("$.id").isEqualTo(2)
                .jsonPath("$.name").isEqualTo("Sucursal Renovada")
                .jsonPath("$.franchiseId").isEqualTo(1);
    }

    @Test
    void updateBranchNameShouldRejectBlankName() {
        webTestClient.patch()
                .uri("/api/v1/branches/2/name")
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue("""
                        {
                          "name": "   "
                        }
                        """)
                .exchange()
                .expectStatus().isBadRequest();

        verifyNoInteractions(updateBranchNameUseCase);
    }
}
