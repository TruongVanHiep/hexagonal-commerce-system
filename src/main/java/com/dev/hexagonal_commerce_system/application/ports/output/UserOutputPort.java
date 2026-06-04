package com.dev.hexagonal_commerce_system.application.ports.output;

import com.dev.hexagonal_commerce_system.domain.model.User;

import java.util.List;
import java.util.Optional;

public interface UserOutputPort {
    User saveUser(User User);
    Optional<User> getUserById(Long id);

    List<User> getAllUsers();

    boolean deleteUserById(Long id);

    boolean updateUser(Long id, User user);

    User getUserByUsername(String username);

    boolean checkUserExists(String username);

    User updateUserProfile(Long userId, String username, String email, String password, String address);
}
