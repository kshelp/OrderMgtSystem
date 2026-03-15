package com.kshelp.ordermgtsystem.config;

import com.kshelp.ordermgtsystem.domain.product.Product;
import com.kshelp.ordermgtsystem.domain.stock.Stock;
import com.kshelp.ordermgtsystem.repository.product.ProductRepository;
import com.kshelp.ordermgtsystem.repository.stock.StockRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Component
public class DemoDataInitializer implements CommandLineRunner {

    private final ProductRepository productRepository;
    private final StockRepository stockRepository;

    public DemoDataInitializer(ProductRepository productRepository, StockRepository stockRepository) {
        this.productRepository = productRepository;
        this.stockRepository = stockRepository;
    }

    @Override
    @Transactional
    public void run(String... args) {
        if (productRepository.count() > 0) {
            return;
        }

        Product coffee = productRepository.save(new Product("아메리카노", BigDecimal.valueOf(4500)));
        Product bagel = productRepository.save(new Product("플레인 베이글", BigDecimal.valueOf(3800)));
        Product cake = productRepository.save(new Product("치즈 케이크", BigDecimal.valueOf(6200)));

        stockRepository.save(new Stock(coffee, 10));
        stockRepository.save(new Stock(bagel, 5));
        stockRepository.save(new Stock(cake, 2));
    }
}
