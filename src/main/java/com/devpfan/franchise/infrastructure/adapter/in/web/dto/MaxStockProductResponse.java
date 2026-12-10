package com.devpfan.franchise.infrastructure.adapter.in.web.dto;

import com.devpfan.franchise.domain.model.MaxStockProduct;

public record MaxStockProductResponse(
        Long productId,
        String productName,
        Integer stock,
        Long branchId,
        String branchName) {

    public static MaxStockProductResponse from(MaxStockProduct result) {
        return new MaxStockProductResponse(
                result.productId(),
                result.productName(),
                result.stock(),
                result.branchId(),
                result.branchName());
    }
}
