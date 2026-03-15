package com.kshelp.ordermgtsystem.service.order;

import com.kshelp.ordermgtsystem.domain.order.Order;
import com.kshelp.ordermgtsystem.domain.product.Product;
import com.kshelp.ordermgtsystem.domain.stock.Stock;
import com.kshelp.ordermgtsystem.dto.order.CreateOrderRequest;
import com.kshelp.ordermgtsystem.dto.order.OrderResponse;
import com.kshelp.ordermgtsystem.exception.OutOfStockException;
import com.kshelp.ordermgtsystem.exception.ResourceNotFoundException;
import com.kshelp.ordermgtsystem.repository.order.OrderRepository;
import com.kshelp.ordermgtsystem.repository.product.ProductRepository;
import com.kshelp.ordermgtsystem.repository.stock.StockRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class OrderServiceImpl implements OrderService {

    private final ProductRepository productRepository;
    private final StockRepository stockRepository;
    private final OrderRepository orderRepository;

    public OrderServiceImpl(
            ProductRepository productRepository,
            StockRepository stockRepository,
            OrderRepository orderRepository
    ) {
        this.productRepository = productRepository;
        this.stockRepository = stockRepository;
        this.orderRepository = orderRepository;
    }

    @Override
    @Transactional
    public OrderResponse createOrder(CreateOrderRequest request) {
        Product product = productRepository.findById(request.productId())
                .orElseThrow(() -> new ResourceNotFoundException("PRODUCT_NOT_FOUND", "상품을 찾을 수 없습니다."));

        Stock stock = stockRepository.findByProductIdForUpdate(product.getId())
                .orElseThrow(() -> new ResourceNotFoundException("STOCK_NOT_FOUND", "재고 정보를 찾을 수 없습니다."));

        if (stock.getQuantity() < request.quantity()) {
            throw new OutOfStockException("재고가 부족합니다.");
        }

        stock.decrease(request.quantity());

        Order order = Order.create(product, request.quantity());
        Order savedOrder = orderRepository.save(order);

        return OrderResponse.from(savedOrder);
    }

    @Override
    @Transactional(readOnly = true)
    public OrderResponse getOrder(Long orderId) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new ResourceNotFoundException("ORDER_NOT_FOUND", "주문을 찾을 수 없습니다."));
        return OrderResponse.from(order);
    }
}
