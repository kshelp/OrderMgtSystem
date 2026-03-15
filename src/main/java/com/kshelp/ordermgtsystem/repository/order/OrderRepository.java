package com.kshelp.ordermgtsystem.repository.order;

import com.kshelp.ordermgtsystem.domain.order.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, Long> {
}
