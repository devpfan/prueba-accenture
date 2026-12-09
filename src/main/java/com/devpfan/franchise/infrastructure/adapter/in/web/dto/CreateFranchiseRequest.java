package com.devpfan.franchise.infrastructure.adapter.in.web.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * DTO de entrada para la creación de una franquicia.
 *
 * @param name nombre de la franquicia
 */
public record CreateFranchiseRequest(
        @NotBlank(message = "El nombre de la franquicia es obligatorio")
        @Size(max = 150, message = "El nombre de la franquicia no puede superar los 150 caracteres")
        String name) {
}
