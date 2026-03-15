package com.kshelp.ordermgtsystem.repository.product;

import com.kshelp.ordermgtsystem.domain.product.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
}
