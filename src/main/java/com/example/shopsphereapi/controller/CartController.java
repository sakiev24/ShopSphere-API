package com.example.shopsphereapi.controller;

import com.example.shopsphereapi.dto.request.AddToCartRequest;
import com.example.shopsphereapi.dto.response.ApiResponse;
import com.example.shopsphereapi.model.entity.ShoppingCart;
import com.example.shopsphereapi.service.CartService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/cart")
@RequiredArgsConstructor
@PreAuthorize("hasRole('CUSTOMER')")
public class CartController {
    private final CartService cartService;

    @GetMapping
    public ResponseEntity<ApiResponse<ShoppingCart>> getCart() {
        ShoppingCart cart = cartService.getCart();
        return ResponseEntity.ok(ApiResponse.success("Cart retrieved successfully", cart));
    }

    @PostMapping("/add")
    public ResponseEntity<ApiResponse<ShoppingCart>> addToCart(@Valid @RequestBody AddToCartRequest request) {
        ShoppingCart cart = cartService.addToCart(request);
        return ResponseEntity.ok(ApiResponse.success("Item added to cart", cart));
    }

    @DeleteMapping("/items/{itemId}")
    public ResponseEntity<ApiResponse<Void>> removeFromCart(@PathVariable Long itemId) {
        cartService.removeFromCart(itemId);
        return ResponseEntity.ok(ApiResponse.success("Item removed from cart"));
    }

    @PutMapping("/items/{itemId}")
    public ResponseEntity<ApiResponse<Void>> updateCartItem(
            @PathVariable Long itemId,
            @RequestParam Integer quantity) {
        cartService.updateCartItem(itemId, quantity);
        return ResponseEntity.ok(ApiResponse.success("Cart item updated"));
    }

    @DeleteMapping
    public ResponseEntity<ApiResponse<Void>> clearCart() {
        cartService.clearCart();
        return ResponseEntity.ok(ApiResponse.success("Cart cleared"));
    }
}