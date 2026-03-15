package com.kshelp.ordermgtsystem.service.order;

import com.kshelp.ordermgtsystem.domain.order.Order;
import com.kshelp.ordermgtsystem.domain.product.Product;
import com.kshelp.ordermgtsystem.domain.stock.Stock;
import com.kshelp.ordermgtsystem.dto.order.CreateOrderRequest;
import com.kshelp.ordermgtsystem.dto.order.OrderResponse;
import com.kshelp.ordermgtsystem.exception.OutOfStockException;
import com.kshelp.ordermgtsystem.repository.order.OrderRepository;
import com.kshelp.ordermgtsystem.repository.product.ProductRepository;
import com.kshelp.ordermgtsystem.repository.stock.StockRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.util.ReflectionTestUtils;

import java.math.BigDecimal;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class OrderServiceImplTest {

    @Mock
    private ProductRepository productRepository;

    @Mock
    private StockRepository stockRepository;

    @Mock
    private OrderRepository orderRepository;

    @InjectMocks
    private OrderServiceImpl orderService;

    @Test
    @DisplayName("BVA-성공: 재고가 정확히 1개이고 주문 수량이 1개면 주문이 성공한다")
    void createOrder_success_whenStockIsOneAndOrderQuantityIsOne() {
        Long productId = 10L;
        Product product = new Product("테스트 상품", BigDecimal.valueOf(1000));
        ReflectionTestUtils.setField(product, "id", productId);
        Stock stock = new Stock(product, 1);
        CreateOrderRequest request = new CreateOrderRequest(productId, 1);

        when(productRepository.findById(productId)).thenReturn(Optional.of(product));
        when(stockRepository.findByProductIdForUpdate(productId)).thenReturn(Optional.of(stock));
        when(orderRepository.save(any(Order.class))).thenAnswer(invocation -> {
            Order order = invocation.getArgument(0);
            ReflectionTestUtils.setField(order, "id", 101L);
            return order;
        });

        OrderResponse response = orderService.createOrder(request);

        assertThat(response.id()).isEqualTo(101L);
        assertThat(response.productId()).isEqualTo(productId);
        assertThat(response.quantity()).isEqualTo(1);
        assertThat(stock.getQuantity()).isZero();
        verify(orderRepository).save(any(Order.class));
    }

    @Test
    @DisplayName("BVA-실패: 재고가 0개이고 주문 수량이 1개면 OutOfStockException이 발생한다")
    void createOrder_fail_whenStockIsZeroAndOrderQuantityIsOne() {
        Long productId = 20L;
        Product product = new Product("테스트 상품", BigDecimal.valueOf(2000));
        ReflectionTestUtils.setField(product, "id", productId);
        Stock stock = new Stock(product, 0);
        CreateOrderRequest request = new CreateOrderRequest(productId, 1);

        when(productRepository.findById(productId)).thenReturn(Optional.of(product));
        when(stockRepository.findByProductIdForUpdate(productId)).thenReturn(Optional.of(stock));

        assertThatThrownBy(() -> orderService.createOrder(request))
                .isInstanceOf(OutOfStockException.class)
                .hasMessage("재고가 부족합니다.");

        assertThat(stock.getQuantity()).isZero();
        verify(orderRepository, never()).save(any(Order.class));
    }
}
