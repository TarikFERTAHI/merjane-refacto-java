package com.nimbleways.springboilerplate.services.implementations;

import com.nimbleways.springboilerplate.entities.Order;
import com.nimbleways.springboilerplate.entities.Product;
import com.nimbleways.springboilerplate.repositories.OrderRepository;
import com.nimbleways.springboilerplate.services.processors.ProductProcessor;
import com.nimbleways.springboilerplate.services.processors.ProductProcessorFactory;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.HashSet;
import java.util.Optional;
import java.util.Set;

import static org.mockito.Mockito.*;

class OrderServiceTest {

    private OrderRepository orderRepository;
    private ProductProcessorFactory processorFactory;
    private OrderService orderService;

    @BeforeEach
    void setUp() {
        orderRepository = Mockito.mock(OrderRepository.class);
        processorFactory = Mockito.mock(ProductProcessorFactory.class);
        orderService = new OrderService(orderRepository, processorFactory);
    }

    @Test
    void testProcessOrder() {
        Order order = new Order();
        order.setId(1L);
        Product product = new Product();
        product.setType("NORMAL");
        Set<Product> items = new HashSet<>();
        items.add(product);
        order.setItems(items);

        when(orderRepository.findById(1L)).thenReturn(Optional.of(order));

        ProductProcessor processor = Mockito.mock(ProductProcessor.class);
        when(processorFactory.getProcessor("NORMAL")).thenReturn(processor);

        orderService.processOrder(1L);

        verify(processor, times(1)).process(product);
    }
}
