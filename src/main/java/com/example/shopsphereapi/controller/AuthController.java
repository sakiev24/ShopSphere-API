package com.example.shopsphereapi.controller;

import com.example.shopsphereapi.dto.request.LoginRequest;
import com.example.shopsphereapi.dto.request.RegisterRequest;
import com.example.shopsphereapi.dto.response.ApiResponse;
import com.example.shopsphereapi.dto.response.UserResponse;
import com.example.shopsphereapi.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {
    private final UserService userService;

    @PostMapping("/register")
    public ResponseEntity<ApiResponse<UserResponse>> register(@Valid @RequestBody RegisterRequest request) {
        UserResponse userResponse = userService.register(request);
        return ResponseEntity.ok(ApiResponse.success("User registered successfully", userResponse));
    }

    @PostMapping("/login")
    public ResponseEntity<ApiResponse<String>> login(@Valid @RequestBody LoginRequest request) {
        // Note: Spring Security handles authentication, this is just a placeholder
        return ResponseEntity.ok(ApiResponse.success("Login endpoint - use HTTP Basic Auth"));
    }
}