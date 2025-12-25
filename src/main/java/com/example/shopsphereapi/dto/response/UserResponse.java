package com.example.shopsphereapi.dto.response;

import com.example.shopsphereapi.model.enums.Role;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserResponse {
    private Long id;
    private String email;
    private String firstName;
    private String lastName;
    private Role role;
    private String shippingAddress;
}