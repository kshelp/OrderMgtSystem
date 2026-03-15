package com.kshelp.ordermgtsystem.repository.stock;

import com.kshelp.ordermgtsystem.domain.stock.Stock;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface StockRepository extends JpaRepository<Stock, Long> {

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("select s from Stock s where s.product.id = :productId")
    Optional<Stock> findByProductIdForUpdate(@Param("productId") Long productId);

    @Query("select s from Stock s join fetch s.product order by s.product.id")
    List<Stock> findAllWithProduct();
}

