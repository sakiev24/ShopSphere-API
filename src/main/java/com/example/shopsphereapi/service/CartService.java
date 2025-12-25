package com.example.shopsphereapi.service;

import com.example.shopsphereapi.dto.request.AddToCartRequest;
import com.example.shopsphereapi.model.entity.ShoppingCart;

public interface CartService {
    ShoppingCart getCart();
    ShoppingCart addToCart(AddToCartRequest request);
    void removeFromCart(Long itemId);
    void updateCartItem(Long itemId, Integer quantity);
    void clearCart();
}