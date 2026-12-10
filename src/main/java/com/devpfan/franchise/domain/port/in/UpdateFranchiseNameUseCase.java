package com.devpfan.franchise.domain.port.in;

import com.devpfan.franchise.domain.model.Franchise;
import reactor.core.publisher.Mono;

public interface UpdateFranchiseNameUseCase {

    Mono<Franchise> updateName(Long franchiseId, String name);
}
