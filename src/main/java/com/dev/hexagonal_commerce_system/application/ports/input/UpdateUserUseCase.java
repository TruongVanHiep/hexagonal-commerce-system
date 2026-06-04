package com.dev.hexagonal_commerce_system.application.ports.input;

import com.dev.hexagonal_commerce_system.domain.model.User;

public interface UpdateUserUseCase {
    boolean updateUser(Long id, User user);

    User updateUserProfile(Long userId, String username, String email, String password, String address);
}
