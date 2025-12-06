package com.food.payment.service;

import com.food.payment.dto.OrderEvent;
import com.food.payment.dto.PaymentEvent;
import com.food.payment.entity.Payment;
import com.food.payment.repository.PaymentRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.util.Random;
import java.util.UUID;

@Service
public class PaymentService {

    private static final Logger logger = LoggerFactory.getLogger(PaymentService.class);

    @Autowired
    private KafkaTemplate<String, PaymentEvent> kafkaTemplate;

    @Autowired
    private PaymentRepository paymentRepository;

    @KafkaListener(topics = "order-events", groupId = "payment-group")
    public void processPayment(OrderEvent event) {
        if ("ORDER_CREATED".equals(event.getStatus())) {
            logger.info("Processing payment for Order ID: " + event.getOrderId());

            // Create Payment Record
            Payment payment = new Payment();
            payment.setOrderId(event.getOrderId());
            payment.setAmount(event.getTotalAmount());
            payment.setStatus("PENDING");
            payment.setPaymentMethod("CREDIT_CARD"); // Mock payment method
            payment.setTransactionId(UUID.randomUUID().toString());

            // Mock Payment Processing
            boolean success = true; // Force success for happy path testing
            String status = success ? "PAYMENT_SUCCESS" : "PAYMENT_FAILED";

            // Update payment status
            payment.setStatus(success ? "SUCCESS" : "FAILED");
            paymentRepository.save(payment);
            logger.info("Payment saved to database for Order ID: " + event.getOrderId());

            // Publish Payment Event
            PaymentEvent paymentEvent = new PaymentEvent(event.getOrderId(), status);
            kafkaTemplate.send("payment-events", paymentEvent);
            logger.info("Payment processed for Order ID: " + event.getOrderId() + ", Status: " + status);
        }
    }
}
