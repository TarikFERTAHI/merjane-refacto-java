package com.nimbleways.springboilerplate.services.implementations;

import com.nimbleways.springboilerplate.entities.Product;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static org.mockito.Mockito.*;

import com.nimbleways.springboilerplate.services.implementations.ProductService;
import com.nimbleways.springboilerplate.services.processors.NormalProductProcessor;

class NormalProductProcessorTest {

    private ProductService productService;
    private NormalProductProcessor processor;

    @BeforeEach
    void setUp() {
        productService = Mockito.mock(ProductService.class);
        processor = new NormalProductProcessor(productService);
    }

    @Test
    void testNormalProductAvailable() {
        Product product = new Product();
        product.setType("NORMAL");
        product.setAvailable(5);

        processor.process(product);

        assert product.getAvailable() == 4;
        verifyNoInteractions(productService);
    }

    @Test
    void testNormalProductUnavailable() {
        Product product = new Product();
        product.setType("NORMAL");
        product.setAvailable(0);
        product.setLeadTime(3);
        product.setName("TestProduct");

        processor.process(product);

        verify(productService, times(1)).notifyDelay(3, product);
    }
}
