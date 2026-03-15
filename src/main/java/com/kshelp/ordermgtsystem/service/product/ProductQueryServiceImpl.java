package com.kshelp.ordermgtsystem.service.product;

import com.kshelp.ordermgtsystem.domain.stock.Stock;
import com.kshelp.ordermgtsystem.dto.product.ProductOrderViewResponse;
import com.kshelp.ordermgtsystem.repository.stock.StockRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ProductQueryServiceImpl implements ProductQueryService {

    private final StockRepository stockRepository;

    public ProductQueryServiceImpl(StockRepository stockRepository) {
        this.stockRepository = stockRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProductOrderViewResponse> getOrderPageProducts() {
        List<Stock> stocks = stockRepository.findAllWithProduct();
        return stocks.stream()
                .map(stock -> new ProductOrderViewResponse(
                        stock.getProduct().getId(),
                        stock.getProduct().getName(),
                        stock.getProduct().getPrice(),
                        stock.getQuantity()
                ))
                .toList();
    }
}
