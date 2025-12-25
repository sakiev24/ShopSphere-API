package com.example.shopsphereapi.service.impl;

import com.example.shopsphereapi.dto.request.AddToCartRequest;
import com.example.shopsphereapi.model.entity.CartItem;
import com.example.shopsphereapi.model.entity.Customer;
import com.example.shopsphereapi.model.entity.Product;
import com.example.shopsphereapi.model.entity.ShoppingCart;
import com.example.shopsphereapi.repository.CartItemRepository;
import com.example.shopsphereapi.repository.ProductRepository;
import com.example.shopsphereapi.repository.ShoppingCartRepository;
import com.example.shopsphereapi.service.CartService;
import com.example.shopsphereapi.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
public class CartServiceImpl implements CartService {
    private final ShoppingCartRepository shoppingCartRepository;
    private final ProductRepository productRepository;
    private final CartItemRepository cartItemRepository;
    private final UserService userService;

    @Override
    public ShoppingCart getCart() {
        Customer customer = (Customer) userService.getAuthenticatedUser();
        return shoppingCartRepository.findByCustomerId(customer.getId())
                .orElseGet(() -> createNewCart(customer));
    }

    @Override
    @Transactional
    public ShoppingCart addToCart(AddToCartRequest request) {
        ShoppingCart cart = getCart();
        Product product = productRepository.findById(request.getProductId())
                .orElseThrow(() -> new RuntimeException("Product not found"));

        // Check stock
        if (product.getStockQuantity() < request.getQuantity()) {
            throw new RuntimeException("Insufficient stock");
        }

        // Check if item already in cart
        cart.getCartItems().stream()
                .filter(item -> item.getProduct().getId().equals(request.getProductId()))
                .findFirst()
                .ifPresentOrElse(
                        item -> {
                            // Update existing item
                            item.setQuantity(item.getQuantity() + request.getQuantity());
                            cartItemRepository.save(item);
                        },
                        () -> {
                            // Add new item
                            CartItem cartItem = new CartItem();
                            cartItem.setCart(cart);
                            cartItem.setProduct(product);
                            cartItem.setQuantity(request.getQuantity());
                            cartItem.setUnitPrice(product.getPrice());
                            cart.getCartItems().add(cartItem);
                        }
                );

        return shoppingCartRepository.save(cart);
    }

    @Override
    @Transactional
    public void removeFromCart(Long itemId) {
        CartItem cartItem = cartItemRepository.findById(itemId)
                .orElseThrow(() -> new RuntimeException("Cart item not found"));

        // Check if cart belongs to current user
        Customer customer = (Customer) userService.getAuthenticatedUser();
        if (!cartItem.getCart().getCustomer().getId().equals(customer.getId())) {
            throw new RuntimeException("Not authorized to modify this cart");
        }

        cartItemRepository.delete(cartItem);
    }

    @Override
    @Transactional
    public void updateCartItem(Long itemId, Integer quantity) {
        CartItem cartItem = cartItemRepository.findById(itemId)
                .orElseThrow(() -> new RuntimeException("Cart item not found"));

        if (quantity <= 0) {
            removeFromCart(itemId);
            return;
        }

        // Check stock
        if (cartItem.getProduct().getStockQuantity() < quantity) {
            throw new RuntimeException("Insufficient stock");
        }

        cartItem.setQuantity(quantity);
        cartItemRepository.save(cartItem);
    }

    @Override
    @Transactional
    public void clearCart() {
        ShoppingCart cart = getCart();
        cart.getCartItems().clear();
        shoppingCartRepository.save(cart);
    }

    private ShoppingCart createNewCart(Customer customer) {
        ShoppingCart cart = new ShoppingCart();
        cart.setCustomer(customer);
        return shoppingCartRepository.save(cart);
    }
}