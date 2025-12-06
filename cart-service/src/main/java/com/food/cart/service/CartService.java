package com.food.cart.service;

import com.food.cart.model.Cart;
import com.food.cart.model.CartItem;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Optional;

@Service
public class CartService {

    @Autowired
    private RedisTemplate<String, Object> redisTemplate;

    private static final String KEY = "Cart";

    public Cart getCart(String userId) {
        Cart cart = (Cart) redisTemplate.opsForHash().get(KEY, userId);
        return cart != null ? cart : new Cart(userId, new ArrayList<>(), 0.0);
    }

    public Cart addItemToCart(String userId, CartItem item) {
        Cart cart = getCart(userId);
        Optional<CartItem> existingItem = cart.getItems().stream()
                .filter(i -> i.getItemId().equals(item.getItemId()))
                .findFirst();

        if (existingItem.isPresent()) {
            existingItem.get().setQuantity(existingItem.get().getQuantity() + item.getQuantity());
        } else {
            cart.getItems().add(item);
        }
        calculateTotal(cart);
        redisTemplate.opsForHash().put(KEY, userId, cart);
        return cart;
    }

    public Cart removeItemFromCart(String userId, Long itemId) {
        Cart cart = getCart(userId);
        cart.getItems().removeIf(i -> i.getItemId().equals(itemId));
        calculateTotal(cart);
        redisTemplate.opsForHash().put(KEY, userId, cart);
        return cart;
    }

    public void clearCart(String userId) {
        redisTemplate.opsForHash().delete(KEY, userId);
    }

    private void calculateTotal(Cart cart) {
        double total = cart.getItems().stream()
                .mapToDouble(i -> i.getPrice() * i.getQuantity())
                .sum();
        cart.setTotalPrice(total);
    }
}
