package com.devpfan.franchise.infrastructure.adapter.out.persistence.mapper;

import com.devpfan.franchise.domain.model.Product;
import com.devpfan.franchise.infrastructure.adapter.out.persistence.entity.ProductEntity;

/**
 * Mapper utilitario entre {@link ProductEntity} y {@link Product}.
 */
public final class ProductPersistenceMapper {

    private ProductPersistenceMapper() {
    }

    public static ProductEntity toEntity(Product product) {
        return ProductEntity.builder()
                .id(product.id())
                .name(product.name())
                .stock(product.stock())
                .branchId(product.branchId())
                .build();
    }

    public static Product toDomain(ProductEntity entity) {
        return new Product(entity.getId(), entity.getName(), entity.getStock(), entity.getBranchId());
    }
}
