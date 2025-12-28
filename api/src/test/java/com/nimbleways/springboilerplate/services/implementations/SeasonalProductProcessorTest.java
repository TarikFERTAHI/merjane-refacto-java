package com.nimbleways.springboilerplate.services.implementations;

import com.nimbleways.springboilerplate.entities.Product;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.time.LocalDate;

import com.nimbleways.springboilerplate.services.implementations.ProductService;
import com.nimbleways.springboilerplate.services.processors.SeasonalProductProcessor;


import static org.mockito.Mockito.*;

class SeasonalProductProcessorTest {

    private ProductService productService;
    private SeasonalProductProcessor processor;

    @BeforeEach
    void setUp() {
        productService = Mockito.mock(ProductService.class);
        processor = new SeasonalProductProcessor(productService);
    }

    @Test
    void testSeasonalProductAvailableDuringSeason() {
        Product product = new Product();
        product.setType("SEASONAL");
        product.setAvailable(5);
        product.setSeasonStartDate(LocalDate.now().minusDays(1));
        product.setSeasonEndDate(LocalDate.now().plusDays(5));

        processor.process(product);

        assert product.getAvailable() == 4;
        verifyNoInteractions(productService);
    }

    @Test
    void testSeasonalProductNotAvailableBeforeSeason() {
        Product product = new Product();
        product.setType("SEASONAL");
        product.setAvailable(5);
        product.setSeasonStartDate(LocalDate.now().plusDays(1));
        product.setSeasonEndDate(LocalDate.now().plusDays(5));

        processor.process(product);

        verify(productService, times(1)).handleSeasonalProduct(product);
    }

    @Test
    void testSeasonalProductNotAvailableAfterSeason() {
        Product product = new Product();
        product.setType("SEASONAL");
        product.setAvailable(5);
        product.setSeasonStartDate(LocalDate.now().minusDays(10));
        product.setSeasonEndDate(LocalDate.now().minusDays(1));

        processor.process(product);

        verify(productService, times(1)).handleSeasonalProduct(product);
    }
}
