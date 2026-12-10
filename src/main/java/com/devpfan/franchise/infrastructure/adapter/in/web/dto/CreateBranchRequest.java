package com.devpfan.franchise.infrastructure.adapter.in.web.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * DTO de entrada para agregar una sucursal a una franquicia.
 *
 * @param name nombre de la sucursal
 */
public record CreateBranchRequest(
        @NotBlank(message = "El nombre de la sucursal es obligatorio")
        @Size(max = 150, message = "El nombre de la sucursal no puede superar los 150 caracteres")
        String name) {
}
