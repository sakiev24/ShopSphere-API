package com.example.shopsphereapi.service.impl;

import com.example.shopsphereapi.dto.request.RegisterRequest;
import com.example.shopsphereapi.dto.response.UserResponse;
import com.example.shopsphereapi.model.entity.Customer;
import com.example.shopsphereapi.model.entity.User;
import com.example.shopsphereapi.repository.UserRepository;
import com.example.shopsphereapi.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
    private final com.example.shopsphereapi.factory.UserFactory userFactory;

    @Override
    @Transactional
    public UserResponse register(RegisterRequest request) {
        // Check if email exists
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email already registered");
        }

        // Create customer using Factory Pattern
        Customer customer = userFactory.createCustomer(request);

        User savedUser = userRepository.save(customer);

        return convertToResponse(savedUser);
    }

    @Override
    public UserResponse getCurrentUser() {
        User user = getAuthenticatedUser();
        return convertToResponse(user);
    }

    @Override
    public User getAuthenticatedUser() {
        Object principal = SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        String email;

        if (principal instanceof UserDetails) {
            email = ((UserDetails) principal).getUsername();
        } else {
            email = principal.toString();
        }

        return userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    private UserResponse convertToResponse(User user) {
        UserResponse response = new UserResponse();
        response.setId(user.getId());
        response.setEmail(user.getEmail());
        response.setFirstName(user.getFirstName());
        response.setLastName(user.getLastName());
        response.setRole(user.getRole());

        if (user instanceof Customer) {
            response.setShippingAddress(((Customer) user).getShippingAddress());
        }

        return response;
    }
}