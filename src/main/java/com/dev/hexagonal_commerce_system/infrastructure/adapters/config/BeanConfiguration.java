package com.dev.hexagonal_commerce_system.infrastructure.adapters.config;

import com.dev.hexagonal_commerce_system.domain.service.CategoryService;
import com.dev.hexagonal_commerce_system.domain.service.ProductService;
import com.dev.hexagonal_commerce_system.domain.service.UserService;
import com.dev.hexagonal_commerce_system.infrastructure.adapters.output.persistence.CategoryRepositoryAdapter;
import com.dev.hexagonal_commerce_system.infrastructure.adapters.output.persistence.ProductRepositoryAdapter;
import com.dev.hexagonal_commerce_system.infrastructure.adapters.output.persistence.UserRepositoryAdapter;
import com.dev.hexagonal_commerce_system.infrastructure.adapters.output.persistence.mapper.CategoryMapper;
import com.dev.hexagonal_commerce_system.infrastructure.adapters.output.persistence.mapper.ProductMapper;
import com.dev.hexagonal_commerce_system.infrastructure.adapters.output.persistence.mapper.UserMapper;
import com.dev.hexagonal_commerce_system.infrastructure.adapters.output.persistence.repository.CategoryRepository;
import com.dev.hexagonal_commerce_system.infrastructure.adapters.output.persistence.repository.ProductRepository;
import com.dev.hexagonal_commerce_system.infrastructure.adapters.output.persistence.repository.UserRepository;
import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class BeanConfiguration {
    @Bean
    public ModelMapper modelMapper(){
        return new ModelMapper();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public UserRepositoryAdapter userRepositoryAdapter(UserRepository userRepository, UserMapper userMapper, PasswordEncoder passwordEncoder){
        return new UserRepositoryAdapter(userRepository,userMapper, passwordEncoder);
    }

    @Bean
    public UserService userService(UserRepositoryAdapter userRepositoryAdapter){
        return new UserService(userRepositoryAdapter);
    }

    @Bean
    public ProductRepositoryAdapter productRepositoryAdapter(ProductRepository productRepository, ProductMapper productMapper,
                                                             ModelMapper mapper){
        return new ProductRepositoryAdapter(productRepository, productMapper, mapper);
    }

    @Bean
    public ProductService productService(ProductRepositoryAdapter productRepositoryAdapter){
        return new ProductService(productRepositoryAdapter);
    }

    @Bean
    public CategoryRepositoryAdapter categoryRepositoryAdapter(CategoryRepository categoryRepository, CategoryMapper mapper){
        return new CategoryRepositoryAdapter(categoryRepository,mapper);
    }

    @Bean
    public CategoryService categoryService(CategoryRepositoryAdapter categoryRepositoryAdapter){
        return new CategoryService(categoryRepositoryAdapter);
    }

}
