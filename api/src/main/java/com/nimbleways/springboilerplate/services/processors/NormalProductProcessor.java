package com.nimbleways.springboilerplate.services.processors;

import com.nimbleways.springboilerplate.entities.Product;
import com.nimbleways.springboilerplate.services.implementations.ProductService;
import org.springframework.stereotype.Service;

@Service
public class NormalProductProcessor implements ProductProcessor {

    private final ProductService productService;

    public NormalProductProcessor(ProductService productService) {
        this.productService = productService;
    }

    @Override
    public void process(Product p) {
        if (p.getAvailable() > 0) {
            p.setAvailable(p.getAvailable() - 1);
        } else {
            productService.notifyDelay(p.getLeadTime(), p);
        }
    }
}

