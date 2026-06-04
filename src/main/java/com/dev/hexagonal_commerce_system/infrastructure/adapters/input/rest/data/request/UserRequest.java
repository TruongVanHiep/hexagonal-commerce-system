package com.dev.hexagonal_commerce_system.infrastructure.adapters.input.rest.data.request;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class UserRequest {
    String username;
    String email;
    String password;
    String role;
    String address;
}
