package com.dev.hexagonal_commerce_system.application.ports.input;

public interface DeleteUserUseCase {
    boolean deleteUserById(Long id);
}
