package com.devpfan.franchise.domain.port.in;

import com.devpfan.franchise.domain.model.Branch;
import reactor.core.publisher.Mono;

/**
 * Caso de uso para agregar una sucursal a una franquicia existente.
 */
public interface AddBranchToFranchiseUseCase {

    Mono<Branch> addBranch(Long franchiseId, String name);
}
