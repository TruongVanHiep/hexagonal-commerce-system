package com.dev.hexagonal_commerce_system.infrastructure.adapters.output.persistence;

import com.dev.hexagonal_commerce_system.application.ports.output.UserOutputPort;
import com.dev.hexagonal_commerce_system.domain.exception.UserNotFoundException;
import com.dev.hexagonal_commerce_system.domain.model.User;
import com.dev.hexagonal_commerce_system.infrastructure.adapters.output.persistence.entity.UserEntity;
import com.dev.hexagonal_commerce_system.infrastructure.adapters.output.persistence.mapper.UserMapper;
import com.dev.hexagonal_commerce_system.infrastructure.adapters.output.persistence.repository.UserRepository;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PACKAGE, makeFinal = true)
public class UserRepositoryAdapter implements UserOutputPort {

    UserRepository userRepository;
    UserMapper userMapper;
    PasswordEncoder passwordEncoder;

    @Override
    public User saveUser(User user) {
        UserEntity userEntity = userMapper.toUserEntity(user);
        // encode password before saving to ensure passwords are stored securely
        if (userEntity.getPassword() != null && !isPasswordEncoded(userEntity.getPassword())) {
            userEntity.setPassword(passwordEncoder.encode(userEntity.getPassword()));
        }
        userRepository.save(userEntity);
        return userMapper.toUser(userEntity);
    }

    @Override
    public Optional<User> getUserById(Long id) {
        UserEntity userEntity = userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("User not found!"));
        User user = userMapper.toUser(userEntity);
        return Optional.of(user);
    }

    @Override
    public List<User> getAllUsers() {
        return userRepository.findAll().stream()
                .map(userMapper::toUser).collect(Collectors.toList());
    }

    @Override
    public boolean deleteUserById(Long id) {
         userRepository.deleteById(id);
         return true;
    }

    @Override
    public boolean updateUser(Long id, User user) {

        UserEntity userUpdate = userRepository.findById(id)
                .orElseThrow(() ->
                        new UserNotFoundException("User not found!"));

        if(user.getUsername() != null) {
            userUpdate.setUsername(user.getUsername());
        }

        if(user.getPassword() != null) {
            userUpdate.setPassword(user.getPassword());
        }

        if(user.getEmail() != null) {
            userUpdate.setEmail(user.getEmail());
        }

        if(user.getAddress() != null) {
            userUpdate.setAddress(user.getAddress());
        }

        if(user.getRole() != null) {
            userUpdate.setRole(user.getRole());
        }
        userRepository.save(userUpdate);
        return true;
    }

    @Override
    public User getUserByUsername(String username) {
        UserEntity userEntity = userRepository.findByUsername(username)
                .orElseThrow(() -> new UserNotFoundException("User not found!"));
        return userMapper.toUser(userEntity);
    }

    @Override
    public boolean checkUserExists(String username) {
        return userRepository.existsByUsername(username);
    }

    @Override
    public User updateUserProfile(Long userId, String username, String email, String password, String address) {
        UserEntity existingUser = userRepository.findById(userId)
                .orElseThrow(() -> new UserNotFoundException("User not found!"));
        if (existingUser == null) {
            return null;
        }

        existingUser.setUsername(username);
        existingUser.setEmail(email);
        existingUser.setAddress(address);

        if (password != null && !password.trim().isEmpty()) {
            existingUser.setPassword(isPasswordEncoded(password) ? password : passwordEncoder.encode(password));
        }
        userRepository.save(existingUser);
        return userMapper.toUser(existingUser);
    }
    private boolean isPasswordEncoded(String password) {
        return password != null
                && (password.startsWith("$2a$") || password.startsWith("$2b$") || password.startsWith("$2y$"));
    }

}
