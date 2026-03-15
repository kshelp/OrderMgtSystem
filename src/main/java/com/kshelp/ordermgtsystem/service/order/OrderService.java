package com.kshelp.ordermgtsystem.service.order;

import com.kshelp.ordermgtsystem.dto.order.CreateOrderRequest;
import com.kshelp.ordermgtsystem.dto.order.OrderResponse;

public interface OrderService {

    OrderResponse createOrder(CreateOrderRequest request);

    OrderResponse getOrder(Long orderId);
}
