package com.devpfan.franchise.domain.model;

/**
 * Resultado del producto con mayor stock de una sucursal.
 */
public record MaxStockProduct(
        Long productId,
        String productName,
        Integer stock,
        Long branchId,
        String branchName) {
}
