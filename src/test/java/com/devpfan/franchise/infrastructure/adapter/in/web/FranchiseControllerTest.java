package com.devpfan.franchise.infrastructure.adapter.in.web;

import com.devpfan.franchise.domain.exception.DuplicateResourceException;
import com.devpfan.franchise.domain.model.Franchise;
import com.devpfan.franchise.domain.port.in.AddBranchToFranchiseUseCase;
import com.devpfan.franchise.domain.port.in.CreateFranchiseUseCase;
import com.devpfan.franchise.infrastructure.config.UseCaseConfig;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webflux.test.autoconfigure.WebFluxTest;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.FilterType;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.reactive.server.WebTestClient;
import reactor.core.publisher.Mono;

import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

@WebFluxTest(
        controllers = FranchiseController.class,
        excludeFilters = @ComponentScan.Filter(
                type = FilterType.ASSIGNABLE_TYPE,
                classes = UseCaseConfig.class))
class FranchiseControllerTest {

    @Autowired
    private WebTestClient webTestClient;

    @MockitoBean
    private CreateFranchiseUseCase createFranchiseUseCase;

    @MockitoBean
    private AddBranchToFranchiseUseCase addBranchToFranchiseUseCase;

    @Test
    void createFranchiseShouldReturnCreatedWhenRequestIsValid() {
        when(createFranchiseUseCase.create("Café Central"))
                .thenReturn(Mono.just(new Franchise(1L, "Café Central")));

        webTestClient.post()
                .uri("/api/v1/franchises")
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue("""
                        {
                          "name": "Café Central"
                        }
                        """)
                .exchange()
                .expectStatus().isCreated()
                .expectBody()
                .jsonPath("$.id").isEqualTo(1)
                .jsonPath("$.name").isEqualTo("Café Central");
    }

    @Test
    void createFranchiseShouldReturnBadRequestWhenNameIsBlank() {
        webTestClient.post()
                .uri("/api/v1/franchises")
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue("""
                        {
                          "name": "   "
                        }
                        """)
                .exchange()
                .expectStatus().isBadRequest()
                .expectBody()
                .jsonPath("$.status").isEqualTo(400)
                .jsonPath("$.path").isEqualTo("/api/v1/franchises")
                .jsonPath("$.details[0]").exists();

        verifyNoInteractions(createFranchiseUseCase);
    }

    @Test
    void createFranchiseShouldReturnConflictWhenFranchiseAlreadyExists() {
        when(createFranchiseUseCase.create("Café Central"))
                .thenReturn(Mono.error(new DuplicateResourceException("Ya existe una franquicia con el nombre: Café Central")));

        webTestClient.post()
                .uri("/api/v1/franchises")
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue("""
                        {
                          "name": "Café Central"
                        }
                        """)
                .exchange()
                .expectStatus().isEqualTo(409)
                .expectBody()
                .jsonPath("$.status").isEqualTo(409)
                .jsonPath("$.message").isEqualTo("Ya existe una franquicia con el nombre: Café Central");
    }

    @Test
    void createFranchiseShouldReturnConflictWhenDataIntegrityViolationOccurs() {
        when(createFranchiseUseCase.create("Café Central"))
                .thenReturn(Mono.error(new DataIntegrityViolationException("uk_franchises_name")));

        webTestClient.post()
                .uri("/api/v1/franchises")
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue("""
                        {
                          "name": "Café Central"
                        }
                        """)
                .exchange()
                .expectStatus().isEqualTo(409)
                .expectBody()
                .jsonPath("$.status").isEqualTo(409)
                .jsonPath("$.path").isEqualTo("/api/v1/franchises");
    }
}
