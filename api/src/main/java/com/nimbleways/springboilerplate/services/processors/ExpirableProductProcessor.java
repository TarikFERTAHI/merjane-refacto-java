package com.nimbleways.springboilerplate.services.processors;

import com.nimbleways.springboilerplate.entities.Product;
import com.nimbleways.springboilerplate.services.implementations.ProductService;
import org.springframework.stereotype.Service;


import java.time.LocalDate;

@Service
public class ExpirableProductProcessor implements ProductProcessor {

    private final ProductService productService;

    public ExpirableProductProcessor(ProductService productService) {
        this.productService = productService;
    }

    @Override
    public void process(Product product) {
        LocalDate now = LocalDate.now();
        if (product.getAvailable() > 0 && product.getExpiryDate().isAfter(now)) {
            product.setAvailable(product.getAvailable() - 1);
        } else {
            productService.handleExpiredProduct(product);
        }
    }
}
