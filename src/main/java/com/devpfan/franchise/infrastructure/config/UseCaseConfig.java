package com.devpfan.franchise.infrastructure.config;

import com.devpfan.franchise.application.usecase.CreateFranchiseService;
import com.devpfan.franchise.domain.port.in.CreateFranchiseUseCase;
import com.devpfan.franchise.domain.port.out.FranchiseRepositoryPort;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Configuración de beans para los casos de uso de la capa de aplicación.
 */
@Configuration
public class UseCaseConfig {

    @Bean
    public CreateFranchiseUseCase createFranchiseUseCase(FranchiseRepositoryPort franchiseRepositoryPort) {
        return new CreateFranchiseService(franchiseRepositoryPort);
    }
}
