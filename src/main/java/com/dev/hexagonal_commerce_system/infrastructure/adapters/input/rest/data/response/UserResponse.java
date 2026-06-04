package com.dev.hexagonal_commerce_system.infrastructure.adapters.input.rest.data.response;

import lombok.Data;

@Data
public class UserResponse {
    Long id;

    String username;

    String email;

    String password;

    String role;

    String address;
}
