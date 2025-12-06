package com.food.delivery.controller;

import com.food.delivery.entity.Delivery;
import com.food.delivery.service.DeliveryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/delivery")
public class DeliveryController {

    @Autowired
    private DeliveryService service;

    @GetMapping("/{orderId}")
    public Delivery getDeliveryStatus(@PathVariable Long orderId) {
        return service.getDeliveryStatus(orderId);
    }

    @PutMapping("/{orderId}/status")
    public Delivery updateStatus(@PathVariable Long orderId, @RequestParam String status) {
        return service.updateStatus(orderId, status);
    }
}
