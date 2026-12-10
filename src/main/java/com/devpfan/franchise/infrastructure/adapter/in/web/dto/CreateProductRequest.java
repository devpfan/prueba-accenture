package com.devpfan.franchise.infrastructure.adapter.in.web.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

/**
 * DTO de entrada para agregar un producto a una sucursal.
 *
 * @param name nombre del producto
 * @param stock cantidad inicial de stock
 */
public record CreateProductRequest(
        @NotBlank(message = "El nombre del producto es obligatorio")
        @Size(max = 150, message = "El nombre del producto no puede superar los 150 caracteres")
        String name,
        @NotNull(message = "El stock del producto es obligatorio")
        @Min(value = 0, message = "El stock del producto debe ser mayor o igual a 0")
        Integer stock) {
}
