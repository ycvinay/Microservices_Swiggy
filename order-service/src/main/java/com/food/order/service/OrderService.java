package com.food.order.service;

import com.food.order.dto.OrderEvent;
import com.food.order.entity.Order;
import com.food.order.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class OrderService {

    @Autowired
    private OrderRepository repository;

    @Autowired
    private KafkaTemplate<String, OrderEvent> kafkaTemplate;

    public Order placeOrder(Order order) {
        order.setStatus("PENDING");
        Order savedOrder = repository.save(order);

        // Publish Event
        OrderEvent event = new OrderEvent(savedOrder.getId(), savedOrder.getUserId(), savedOrder.getTotalAmount(),
                "ORDER_CREATED");
        kafkaTemplate.send("order-events", event);

        return savedOrder;
    }

    public Order getOrder(Long id) {
        return repository.findById(id).orElseThrow(() -> new RuntimeException("Order not found"));
    }

    public Order updateStatus(Long id, String status) {
        Order order = getOrder(id);
        order.setStatus(status);
        return repository.save(order);
    }
}
