package com.dev.hexagonal_commerce_system.domain.service;

import com.dev.hexagonal_commerce_system.application.ports.input.CreateProductUseCase;
import com.dev.hexagonal_commerce_system.application.ports.input.DeleteProductUseCase;
import com.dev.hexagonal_commerce_system.application.ports.input.GetProductUseCase;
import com.dev.hexagonal_commerce_system.application.ports.input.UpdateProductUseCase;
import com.dev.hexagonal_commerce_system.application.ports.output.ProductOutPort;
import com.dev.hexagonal_commerce_system.domain.exception.ProductNotFoundException;
import com.dev.hexagonal_commerce_system.domain.model.Product;
import com.dev.hexagonal_commerce_system.domain.model.User;
import lombok.AllArgsConstructor;

import java.util.List;
import java.util.Optional;

@AllArgsConstructor
public class ProductService implements CreateProductUseCase, GetProductUseCase, DeleteProductUseCase, UpdateProductUseCase {
    private final ProductOutPort productOutPort;

    @Override
    public Product createProduct(Product product) {
        return productOutPort.saveProduct(product);
    }

    @Override
    public boolean deleteProductById(Long id) {
        return productOutPort.deleteProductById(id);
    }

    @Override
    public Product getProductById(Long id) {
        return productOutPort.getProductById(id)
                .orElseThrow(() -> new ProductNotFoundException("Product not found!"));
    }

    @Override
    public List<Product> getAllProducts() {
        return productOutPort.getAllProducts();
    }

    @Override
    public boolean updateProduct(Long id, Product product) {
        return productOutPort.updateProduct(id, product);
    }
}
