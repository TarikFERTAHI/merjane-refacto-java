package com.nimbleways.springboilerplate.services.implementations;

import com.nimbleways.springboilerplate.entities.Product;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.time.LocalDate;

import static org.mockito.Mockito.*;

import com.nimbleways.springboilerplate.services.implementations.ProductService;
import com.nimbleways.springboilerplate.services.processors.ExpirableProductProcessor;

class ExpirableProductProcessorTest {

    private ProductService productService;
    private ExpirableProductProcessor processor;

    @BeforeEach
    void setUp() {
        productService = Mockito.mock(ProductService.class);
        processor = new ExpirableProductProcessor(productService);
    }

    @Test
    void testExpirableProductAvailable() {
        Product product = new Product();
        product.setType("EXPIRABLE");
        product.setAvailable(5);
        product.setExpiryDate(LocalDate.now().plusDays(5));

        processor.process(product);

        assert product.getAvailable() == 4;
        verifyNoInteractions(productService);
    }

    @Test
    void testExpirableProductExpired() {
        Product product = new Product();
        product.setType("EXPIRABLE");
        product.setAvailable(5);
        product.setExpiryDate(LocalDate.now().minusDays(1));

        processor.process(product);

        verify(productService, times(1)).handleExpiredProduct(product);
    }

    @Test
    void testExpirableProductUnavailable() {
        Product product = new Product();
        product.setType("EXPIRABLE");
        product.setAvailable(0);
        product.setExpiryDate(LocalDate.now().plusDays(5));

        processor.process(product);

        verify(productService, times(1)).handleExpiredProduct(product);
    }
}
