package com.devpfan.franchise.infrastructure.adapter.in.web.dto;

import com.devpfan.franchise.domain.model.Product;

/**
 * DTO de respuesta que representa un producto.
 *
 * @param id identificador único del producto
 * @param name nombre del producto
 * @param stock cantidad disponible en inventario
 * @param branchId identificador de la sucursal asociada
 */
public record ProductResponse(Long id, String name, Integer stock, Long branchId) {

    public static ProductResponse from(Product product) {
        return new ProductResponse(product.id(), product.name(), product.stock(), product.branchId());
    }
}
