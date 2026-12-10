package com.devpfan.franchise.infrastructure.config;

import com.devpfan.franchise.application.usecase.AddBranchToFranchiseService;
import com.devpfan.franchise.application.usecase.AddProductToBranchService;
import com.devpfan.franchise.application.usecase.CreateFranchiseService;
import com.devpfan.franchise.application.usecase.DeleteProductFromBranchService;
import com.devpfan.franchise.application.usecase.GetMaxStockProductsService;
import com.devpfan.franchise.application.usecase.UpdateBranchNameService;
import com.devpfan.franchise.application.usecase.UpdateFranchiseNameService;
import com.devpfan.franchise.application.usecase.UpdateProductNameService;
import com.devpfan.franchise.application.usecase.UpdateProductStockService;
import com.devpfan.franchise.domain.port.in.AddBranchToFranchiseUseCase;
import com.devpfan.franchise.domain.port.in.AddProductToBranchUseCase;
import com.devpfan.franchise.domain.port.in.CreateFranchiseUseCase;
import com.devpfan.franchise.domain.port.in.DeleteProductFromBranchUseCase;
import com.devpfan.franchise.domain.port.in.GetMaxStockProductsUseCase;
import com.devpfan.franchise.domain.port.in.UpdateBranchNameUseCase;
import com.devpfan.franchise.domain.port.in.UpdateFranchiseNameUseCase;
import com.devpfan.franchise.domain.port.in.UpdateProductNameUseCase;
import com.devpfan.franchise.domain.port.in.UpdateProductStockUseCase;
import com.devpfan.franchise.domain.port.out.BranchRepositoryPort;
import com.devpfan.franchise.domain.port.out.FranchiseRepositoryPort;
import com.devpfan.franchise.domain.port.out.ProductRepositoryPort;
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

    @Bean
    public AddBranchToFranchiseUseCase addBranchToFranchiseUseCase(
            FranchiseRepositoryPort franchiseRepositoryPort,
            BranchRepositoryPort branchRepositoryPort) {
        return new AddBranchToFranchiseService(franchiseRepositoryPort, branchRepositoryPort);
    }

    @Bean
    public AddProductToBranchUseCase addProductToBranchUseCase(
            BranchRepositoryPort branchRepositoryPort,
            ProductRepositoryPort productRepositoryPort) {
        return new AddProductToBranchService(branchRepositoryPort, productRepositoryPort);
    }

    @Bean
    public DeleteProductFromBranchUseCase deleteProductFromBranchUseCase(
            BranchRepositoryPort branchRepositoryPort,
            ProductRepositoryPort productRepositoryPort) {
        return new DeleteProductFromBranchService(branchRepositoryPort, productRepositoryPort);
    }

    @Bean
    public UpdateProductStockUseCase updateProductStockUseCase(ProductRepositoryPort productRepositoryPort) {
        return new UpdateProductStockService(productRepositoryPort);
    }

    @Bean
    public GetMaxStockProductsUseCase getMaxStockProductsUseCase(
            FranchiseRepositoryPort franchiseRepositoryPort,
            ProductRepositoryPort productRepositoryPort) {
        return new GetMaxStockProductsService(franchiseRepositoryPort, productRepositoryPort);
    }

    @Bean
    public UpdateFranchiseNameUseCase updateFranchiseNameUseCase(
            FranchiseRepositoryPort franchiseRepositoryPort) {
        return new UpdateFranchiseNameService(franchiseRepositoryPort);
    }

    @Bean
    public UpdateBranchNameUseCase updateBranchNameUseCase(BranchRepositoryPort branchRepositoryPort) {
        return new UpdateBranchNameService(branchRepositoryPort);
    }

    @Bean
    public UpdateProductNameUseCase updateProductNameUseCase(ProductRepositoryPort productRepositoryPort) {
        return new UpdateProductNameService(productRepositoryPort);
    }
}
