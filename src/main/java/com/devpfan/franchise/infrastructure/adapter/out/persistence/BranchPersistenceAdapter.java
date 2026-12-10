package com.devpfan.franchise.infrastructure.adapter.out.persistence;

import com.devpfan.franchise.domain.model.Branch;
import com.devpfan.franchise.domain.port.out.BranchRepositoryPort;
import com.devpfan.franchise.infrastructure.adapter.out.persistence.mapper.BranchPersistenceMapper;
import com.devpfan.franchise.infrastructure.adapter.out.persistence.repository.BranchR2dbcRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Mono;

/**
 * Adaptador de persistencia R2DBC que implementa {@link BranchRepositoryPort}.
 */
@Repository
@RequiredArgsConstructor
public class BranchPersistenceAdapter implements BranchRepositoryPort {

    private final BranchR2dbcRepository branchR2dbcRepository;

    @Override
    public Mono<Branch> save(Branch branch) {
        return branchR2dbcRepository.save(BranchPersistenceMapper.toEntity(branch))
                .map(BranchPersistenceMapper::toDomain);
    }

    @Override
    public Mono<Branch> findById(Long id) {
        return branchR2dbcRepository.findById(id)
                .map(BranchPersistenceMapper::toDomain);
    }

    @Override
    public Mono<Boolean> existsById(Long id) {
        return branchR2dbcRepository.existsById(id);
    }

    @Override
    public Mono<Boolean> existsByFranchiseIdAndName(Long franchiseId, String name) {
        return branchR2dbcRepository.existsByFranchiseIdAndName(franchiseId, name);
    }
}
