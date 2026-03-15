package com.kshelp.ordermgtsystem.controller.view;

import com.kshelp.ordermgtsystem.service.product.ProductQueryService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class OrderPageController {

    private final ProductQueryService productQueryService;

    public OrderPageController(ProductQueryService productQueryService) {
        this.productQueryService = productQueryService;
    }

    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("products", productQueryService.getOrderPageProducts());
        return "index";
    }
}
