package com.devpfan.franchise.domain.port.in;

import com.devpfan.franchise.domain.model.Branch;
import reactor.core.publisher.Mono;

public interface UpdateBranchNameUseCase {

    Mono<Branch> updateName(Long branchId, String name);
}
