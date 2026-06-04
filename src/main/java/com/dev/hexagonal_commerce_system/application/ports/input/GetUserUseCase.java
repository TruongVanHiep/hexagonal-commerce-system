package com.dev.hexagonal_commerce_system.application.ports.input;

import com.dev.hexagonal_commerce_system.domain.model.User;

import java.util.List;

public interface GetUserUseCase {
    User getUserById(Long id);
    List<User> getAllUsers();

    User getUserByUsername(String username);

    boolean checkUserExists(String username);
}
