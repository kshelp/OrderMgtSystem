package com.kshelp.ordermgtsystem.dto.order;

import com.kshelp.ordermgtsystem.domain.order.Order;
import com.kshelp.ordermgtsystem.domain.order.OrderStatus;

import java.time.LocalDateTime;

public record OrderResponse(
        Long id,
        Long productId,
        int quantity,
        OrderStatus status,
        LocalDateTime orderedAt
) {
    public static OrderResponse from(Order order) {
        return new OrderResponse(
                order.getId(),
                order.getProduct().getId(),
                order.getQuantity(),
                order.getStatus(),
                order.getOrderedAt()
        );
    }
}
