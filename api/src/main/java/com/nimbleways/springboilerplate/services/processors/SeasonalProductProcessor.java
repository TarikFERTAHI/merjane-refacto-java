package com.nimbleways.springboilerplate.services.processors;
import com.nimbleways.springboilerplate.services.implementations.ProductService;


import com.nimbleways.springboilerplate.entities.Product;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class SeasonalProductProcessor implements ProductProcessor {

    private final ProductService productService;

    public SeasonalProductProcessor(ProductService productService) {
        this.productService = productService;
    }

    @Override
    public void process(Product product) {
        LocalDate now = LocalDate.now();
        if (now.isAfter(product.getSeasonStartDate())
                && now.isBefore(product.getSeasonEndDate())
                && product.getAvailable() > 0) {
            product.setAvailable(product.getAvailable() - 1);
        } else {
            productService.handleSeasonalProduct(product);
        }
    }
}
