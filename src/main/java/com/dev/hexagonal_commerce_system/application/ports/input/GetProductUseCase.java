package com.dev.hexagonal_commerce_system.application.ports.input;

import com.dev.hexagonal_commerce_system.domain.model.Product;
import com.dev.hexagonal_commerce_system.domain.model.User;

import java.util.List;

public interface GetProductUseCase {
    Product getProductById(Long id);
    List<Product> getAllProducts();
}
