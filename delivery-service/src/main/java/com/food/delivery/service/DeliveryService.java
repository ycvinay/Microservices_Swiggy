package com.food.delivery.service;

import com.food.delivery.dto.PaymentEvent;
import com.food.delivery.entity.Delivery;
import com.food.delivery.repository.DeliveryRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class DeliveryService {

    private static final Logger logger = LoggerFactory.getLogger(DeliveryService.class);

    @Autowired
    private DeliveryRepository repository;

    @KafkaListener(topics = "payment-events", groupId = "delivery-group")
    public void assignDelivery(PaymentEvent event) {
        if ("PAYMENT_SUCCESS".equals(event.getStatus())) {
            logger.info("Assigning delivery for Order ID: " + event.getOrderId());

            Delivery delivery = new Delivery();
            delivery.setOrderId(event.getOrderId());
            delivery.setDeliveryPerson("John Doe"); // Assign random driver
            delivery.setStatus("ASSIGNED");
            delivery.setLocation("Restaurant Location");

            repository.save(delivery);
            logger.info("Delivery assigned for Order ID: " + event.getOrderId());
        }
    }

    public Delivery getDeliveryStatus(Long orderId) {
        return repository.findByOrderId(orderId).orElseThrow(() -> new RuntimeException("Delivery not found"));
    }

    public Delivery updateStatus(Long orderId, String status) {
        Delivery delivery = getDeliveryStatus(orderId);
        delivery.setStatus(status);
        return repository.save(delivery);
    }
}
