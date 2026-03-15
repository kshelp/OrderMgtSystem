package com.kshelp.ordermgtsystem.service.product;

import com.kshelp.ordermgtsystem.dto.product.ProductOrderViewResponse;

import java.util.List;

public interface ProductQueryService {

    List<ProductOrderViewResponse> getOrderPageProducts();
}
