package com.devpfan.franchise.infrastructure.adapter.in.web.dto;

import com.devpfan.franchise.domain.model.Branch;

/**
 * DTO de respuesta que representa una sucursal.
 *
 * @param id identificador único de la sucursal
 * @param name nombre de la sucursal
 * @param franchiseId identificador de la franquicia asociada
 */
public record BranchResponse(Long id, String name, Long franchiseId) {

    public static BranchResponse from(Branch branch) {
        return new BranchResponse(branch.id(), branch.name(), branch.franchiseId());
    }
}
