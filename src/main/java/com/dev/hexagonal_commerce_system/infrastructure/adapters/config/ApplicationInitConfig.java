package com.dev.hexagonal_commerce_system.infrastructure.adapters.config;

import com.dev.hexagonal_commerce_system.infrastructure.adapters.output.persistence.entity.UserEntity;
import com.dev.hexagonal_commerce_system.infrastructure.adapters.output.persistence.repository.UserRepository;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class ApplicationInitConfig {

    PasswordEncoder passwordEncoder;

    @Bean
    ApplicationRunner applicationRunner(UserRepository userRepository){
        return args -> {
            if (userRepository.findByUsername("admin").isEmpty()){
                UserEntity user = UserEntity.builder()
                        .username("admin")
                        .email("admin@gmail.com")
                        .password(passwordEncoder.encode("admin"))
                        .role("ROLE_ADMIN")
                        .build();
                userRepository.save(user);
                System.out.println("--> [Init] Khởi tạo tài khoản Admin mặc định thành công!");
            } else {
                System.out.println("--> [Init] Tài khoản Admin đã tồn tại. Bỏ qua bước khởi tạo.");
            }
        };
    }
}
