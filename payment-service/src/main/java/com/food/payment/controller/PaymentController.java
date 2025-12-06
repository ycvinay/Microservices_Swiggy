package com.food.payment.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/payment")
public class PaymentController {
    // Payment is triggered by event, but we can add manual endpoints if needed.
    @PostMapping("/pay")
    public String pay() {
        return "Payment is processed via Events";
    }
}
