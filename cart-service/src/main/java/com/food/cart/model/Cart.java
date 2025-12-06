package com.food.cart.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.redis.core.RedisHash;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@RedisHash("Cart")
public class Cart implements Serializable {
    @Id
    private String userId; // Using String for Redis ID, though User ID is Long
    private List<CartItem> items = new ArrayList<>();
    private Double totalPrice;
}
