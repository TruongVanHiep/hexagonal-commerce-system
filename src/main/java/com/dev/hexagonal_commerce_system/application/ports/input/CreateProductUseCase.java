package com.dev.hexagonal_commerce_system.application.ports.input;

import com.dev.hexagonal_commerce_system.domain.model.Product;
import com.dev.hexagonal_commerce_system.domain.model.User;

public interface CreateProductUseCase {
    Product createProduct(Product product);
}
