package com.food.cart.controller;

import com.food.cart.model.Cart;
import com.food.cart.model.CartItem;
import com.food.cart.service.CartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/cart")
public class CartController {

    @Autowired
    private CartService service;

    @GetMapping("/{userId}")
    public Cart getCart(@PathVariable String userId) {
        return service.getCart(userId);
    }

    @PostMapping("/{userId}/add")
    public Cart addToCart(@PathVariable String userId, @RequestBody CartItem item) {
        return service.addItemToCart(userId, item);
    }

    @DeleteMapping("/{userId}/remove/{itemId}")
    public Cart removeFromCart(@PathVariable String userId, @PathVariable Long itemId) {
        return service.removeItemFromCart(userId, itemId);
    }

    @DeleteMapping("/{userId}/clear")
    public void clearCart(@PathVariable String userId) {
        service.clearCart(userId);
    }
}
