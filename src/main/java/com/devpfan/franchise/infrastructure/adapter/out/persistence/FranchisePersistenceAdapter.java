package com.devpfan.franchise.infrastructure.adapter.out.persistence;

import com.devpfan.franchise.domain.model.Franchise;
import com.devpfan.franchise.domain.port.out.FranchiseRepositoryPort;
import com.devpfan.franchise.infrastructure.adapter.out.persistence.mapper.FranchisePersistenceMapper;
import com.devpfan.franchise.infrastructure.adapter.out.persistence.repository.FranchiseR2dbcRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Mono;

/**
 * Adaptador de persistencia R2DBC que implementa {@link FranchiseRepositoryPort}.
 */
@Repository
@RequiredArgsConstructor
public class FranchisePersistenceAdapter implements FranchiseRepositoryPort {

    private final FranchiseR2dbcRepository franchiseR2dbcRepository;

    @Override
    public Mono<Franchise> save(Franchise franchise) {
        return franchiseR2dbcRepository.save(FranchisePersistenceMapper.toEntity(franchise))
                .map(FranchisePersistenceMapper::toDomain);
    }

    @Override
    public Mono<Franchise> findById(Long id) {
        return franchiseR2dbcRepository.findById(id)
                .map(FranchisePersistenceMapper::toDomain);
    }

    @Override
    public Mono<Boolean> existsByName(String name) {
        return franchiseR2dbcRepository.existsByName(name);
    }

    @Override
    public Mono<Boolean> existsById(Long id) {
        return franchiseR2dbcRepository.existsById(id);
    }
}
