package com.kshelp.ordermgtsystem.dto.product;

import java.math.BigDecimal;

public record ProductOrderViewResponse(
        Long productId,
        String productName,
        BigDecimal price,
        int stockQuantity
) {
}
