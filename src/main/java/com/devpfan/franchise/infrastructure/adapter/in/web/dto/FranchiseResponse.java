package com.devpfan.franchise.infrastructure.adapter.in.web.dto;

import com.devpfan.franchise.domain.model.Franchise;

/**
 * DTO de respuesta que representa una franquicia.
 *
 * @param id identificador único de la franquicia
 * @param name nombre de la franquicia
 */
public record FranchiseResponse(Long id, String name) {

    public static FranchiseResponse from(Franchise franchise) {
        return new FranchiseResponse(franchise.id(), franchise.name());
    }
}
