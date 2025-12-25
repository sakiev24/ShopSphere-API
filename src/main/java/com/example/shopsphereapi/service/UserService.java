package com.example.shopsphereapi.service;

import com.example.shopsphereapi.dto.request.RegisterRequest;
import com.example.shopsphereapi.dto.response.UserResponse;
import com.example.shopsphereapi.model.entity.User;

public interface UserService {
    UserResponse register(RegisterRequest request);
    UserResponse getCurrentUser();
    User getAuthenticatedUser();
}