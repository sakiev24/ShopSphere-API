package com.example.shopsphereapi.factory;

import com.example.shopsphereapi.dto.request.RegisterRequest;
import com.example.shopsphereapi.model.entity.Customer;
import com.example.shopsphereapi.model.entity.ShoppingCart;
import com.example.shopsphereapi.model.enums.Role;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class UserFactory {
    private final PasswordEncoder passwordEncoder;

    public Customer createCustomer(RegisterRequest request) {
        Customer customer = Customer.builder()
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .firstName(request.getFirstName())
                .lastName(request.getLastName())
                .shippingAddress(request.getShippingAddress())
                .role(Role.ROLE_CUSTOMER)
                .active(true)
                .build();

        // Create shopping cart for customer
        ShoppingCart cart = new ShoppingCart();
        cart.setCustomer(customer);
        customer.setShoppingCart(cart);

        return customer;
    }
}
