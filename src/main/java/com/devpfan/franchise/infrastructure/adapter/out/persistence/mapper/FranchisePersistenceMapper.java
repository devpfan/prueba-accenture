package com.devpfan.franchise.infrastructure.adapter.out.persistence.mapper;

import com.devpfan.franchise.domain.model.Franchise;
import com.devpfan.franchise.infrastructure.adapter.out.persistence.entity.FranchiseEntity;

/**
 * Mapper utilitario entre {@link FranchiseEntity} y {@link Franchise}.
 */
public final class FranchisePersistenceMapper {

    private FranchisePersistenceMapper() {
    }

    public static FranchiseEntity toEntity(Franchise franchise) {
        return FranchiseEntity.builder()
                .id(franchise.id())
                .name(franchise.name())
                .build();
    }

    public static Franchise toDomain(FranchiseEntity entity) {
        return new Franchise(entity.getId(), entity.getName());
    }
}
