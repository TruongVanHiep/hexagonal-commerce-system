package com.dev.hexagonal_commerce_system.domain.service;

import com.dev.hexagonal_commerce_system.application.ports.input.CreateUserUseCase;
import com.dev.hexagonal_commerce_system.application.ports.input.DeleteUserUseCase;
import com.dev.hexagonal_commerce_system.application.ports.input.GetUserUseCase;
import com.dev.hexagonal_commerce_system.application.ports.input.UpdateUserUseCase;
import com.dev.hexagonal_commerce_system.application.ports.output.UserOutputPort;
import com.dev.hexagonal_commerce_system.domain.exception.UserNotFoundException;
import com.dev.hexagonal_commerce_system.domain.model.User;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.experimental.FieldDefaults;

import java.util.List;

@AllArgsConstructor
public class UserService implements CreateUserUseCase, GetUserUseCase, DeleteUserUseCase, UpdateUserUseCase {

    private final UserOutputPort userOutputPort;

    @Override
    public User createUser(User user) {
        return userOutputPort.saveUser(user);
    }

    @Override
    public User getUserById(Long id) {
        return userOutputPort.getUserById(id)
                .orElseThrow(() -> new UserNotFoundException("User not found!"));
    }

    @Override
    public List<User> getAllUsers() {
        return userOutputPort.getAllUsers();
    }

    @Override
    public User getUserByUsername(String username) {
        return userOutputPort.getUserByUsername(username);
    }

    @Override
    public boolean checkUserExists(String username) {
        return userOutputPort.checkUserExists(username);
    }

    @Override
    public boolean deleteUserById(Long id) {
        return userOutputPort.deleteUserById(id);
    }

    @Override
    public boolean updateUser(Long id, User user) {
        return userOutputPort.updateUser(id,user);
    }

    @Override
    public User updateUserProfile(Long userId, String username, String email, String password, String address) {
        return userOutputPort.updateUserProfile(userId,username,email,password,address);
    }
}
