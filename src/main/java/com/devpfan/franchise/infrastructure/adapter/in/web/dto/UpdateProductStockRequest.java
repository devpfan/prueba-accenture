package com.devpfan.franchise.infrastructure.adapter.in.web.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

/**
 * DTO de entrada para modificar el stock de un producto.
 *
 * @param stock nueva cantidad de stock
 */
public record UpdateProductStockRequest(
        @NotNull(message = "El stock del producto es obligatorio")
        @Min(value = 0, message = "El stock del producto debe ser mayor o igual a 0")
        Integer stock) {
}
