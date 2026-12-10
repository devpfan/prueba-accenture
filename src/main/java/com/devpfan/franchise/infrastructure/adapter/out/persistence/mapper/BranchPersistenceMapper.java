package com.devpfan.franchise.infrastructure.adapter.out.persistence.mapper;

import com.devpfan.franchise.domain.model.Branch;
import com.devpfan.franchise.infrastructure.adapter.out.persistence.entity.BranchEntity;

/**
 * Mapper utilitario entre {@link BranchEntity} y {@link Branch}.
 */
public final class BranchPersistenceMapper {

    private BranchPersistenceMapper() {
    }

    public static BranchEntity toEntity(Branch branch) {
        return BranchEntity.builder()
                .id(branch.id())
                .name(branch.name())
                .franchiseId(branch.franchiseId())
                .build();
    }

    public static Branch toDomain(BranchEntity entity) {
        return new Branch(entity.getId(), entity.getName(), entity.getFranchiseId());
    }
}
