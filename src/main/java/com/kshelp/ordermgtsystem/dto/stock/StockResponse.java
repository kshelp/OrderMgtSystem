package com.kshelp.ordermgtsystem.dto.stock;

import com.kshelp.ordermgtsystem.domain.stock.Stock;

public record StockResponse(
        Long id,
        Long productId,
        int quantity
) {
    public static StockResponse from(Stock stock) {
        return new StockResponse(stock.getId(), stock.getProduct().getId(), stock.getQuantity());
    }
}
