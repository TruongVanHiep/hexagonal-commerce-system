package com.dev.hexagonal_commerce_system.infrastructure.adapters.output.persistence;

import com.dev.hexagonal_commerce_system.application.ports.output.ProductOutPort;
import com.dev.hexagonal_commerce_system.domain.exception.ProductNotFoundException;
import com.dev.hexagonal_commerce_system.domain.model.Product;
import com.dev.hexagonal_commerce_system.infrastructure.adapters.output.persistence.entity.CategoryEntity;
import com.dev.hexagonal_commerce_system.infrastructure.adapters.output.persistence.entity.ProductEntity;
import com.dev.hexagonal_commerce_system.infrastructure.adapters.output.persistence.entity.UserEntity;
import com.dev.hexagonal_commerce_system.infrastructure.adapters.output.persistence.mapper.ProductMapper;
import com.dev.hexagonal_commerce_system.infrastructure.adapters.output.persistence.repository.ProductRepository;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.modelmapper.ModelMapper;

import java.util.List;
import java.util.Optional;
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PACKAGE, makeFinal = true)
public class ProductRepositoryAdapter implements ProductOutPort {
    ProductRepository productRepository;
    ProductMapper productMapper;
    ModelMapper mapper;

    @Override
    public Product saveProduct(Product product) {
        ProductEntity productEntity = productMapper.toProductEntity(product);
        productRepository.save(productEntity);
        return productMapper.toProduct(productEntity);
    }

    @Override
    public Optional<Product> getProductById(Long id) {
        ProductEntity productEntity = productRepository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException("Product not found!"));
        Product product = productMapper.toProduct(productEntity);
        return Optional.of(product);
    }

    @Override
    public List<Product> getAllProducts() {
        return productRepository.findAll().stream()
                .map(productMapper::toProduct)
                .toList();
    }

    @Override
    public boolean deleteProductById(Long id) {
        productRepository.deleteById(id);
        return true;
    }

    @Override
    public boolean updateProduct(Long id, Product product) {
        ProductEntity productEntity = productRepository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException("Product not found!"));
        productEntity.setName(product.getName());
        productEntity.setCategory(mapper.map(product.getCategory(), CategoryEntity.class));
        productEntity.setCustomer(mapper.map(product.getCustomer(), UserEntity.class));
        productEntity.setImage(product.getImage());
        productEntity.setPrice(product.getPrice());
        productEntity.setDescription(product.getDescription());
        productEntity.setQuantity(product.getQuantity());
        productEntity.setWeight(product.getWeight());
        productRepository.save(productEntity);
        return false;
    }
}
