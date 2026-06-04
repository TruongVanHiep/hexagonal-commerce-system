package com.dev.hexagonal_commerce_system.application.ports.input;

import com.dev.hexagonal_commerce_system.domain.model.User;

public interface CreateUserUseCase {
    User createUser(User user);
}
