package com.nimbleways.springboilerplate.services.implementations;

import com.nimbleways.springboilerplate.entities.Order;
import com.nimbleways.springboilerplate.entities.Product;
import com.nimbleways.springboilerplate.repositories.OrderRepository;
import com.nimbleways.springboilerplate.services.processors.ProductProcessor;
import com.nimbleways.springboilerplate.services.processors.ProductProcessorFactory;
import org.springframework.stereotype.Service;

import java.util.Set;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final ProductProcessorFactory processorFactory;

    public OrderService(OrderRepository orderRepository, ProductProcessorFactory processorFactory) {
        this.orderRepository = orderRepository;
        this.processorFactory = processorFactory;
    }

    public void processOrder(Long orderId) {
        var order = orderRepository.findById(orderId).orElseThrow();
        var products = order.getItems();
        for (Product p : products) {
            var processor = processorFactory.getProcessor(p.getType());
            processor.process(p);
        }
    }
}
