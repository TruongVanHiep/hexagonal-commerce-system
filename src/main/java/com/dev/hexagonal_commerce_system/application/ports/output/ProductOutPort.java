package com.dev.hexagonal_commerce_system.application.ports.output;

import com.dev.hexagonal_commerce_system.domain.model.Product;
import com.dev.hexagonal_commerce_system.domain.model.User;

import java.util.List;
import java.util.Optional;

public interface ProductOutPort {
    Product saveProduct(Product product);
    Optional<Product> getProductById(Long id);

    List<Product> getAllProducts();

    boolean deleteProductById(Long id);

    boolean updateProduct(Long id, Product product);
}
