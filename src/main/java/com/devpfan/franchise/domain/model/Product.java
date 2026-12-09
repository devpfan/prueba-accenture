package com.devpfan.franchise.domain.model;

/**
 * Modelo de dominio que representa un producto ofertado en una sucursal.
 *
 * @param id identificador único del producto
 * @param name nombre del producto
 * @param stock cantidad disponible en inventario
 * @param branchId identificador de la sucursal asociada
 */
public record Product(Long id, String name, Integer stock, Long branchId) {
}

