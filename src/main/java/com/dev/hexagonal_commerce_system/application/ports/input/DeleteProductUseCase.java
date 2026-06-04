package com.dev.hexagonal_commerce_system.application.ports.input;

public interface DeleteProductUseCase {
    boolean deleteProductById(Long id);
}
