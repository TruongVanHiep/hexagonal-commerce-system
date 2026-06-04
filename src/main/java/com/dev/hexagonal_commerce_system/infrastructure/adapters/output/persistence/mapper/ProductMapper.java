package com.dev.hexagonal_commerce_system.infrastructure.adapters.output.persistence.mapper;

import com.dev.hexagonal_commerce_system.domain.model.Product;
import com.dev.hexagonal_commerce_system.infrastructure.adapters.output.persistence.entity.ProductEntity;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class ProductMapper {
    private final ModelMapper modelMapper;

    public Product toProduct(ProductEntity productEntity){
        return modelMapper.map(productEntity, Product.class);
    }

    public ProductEntity toProductEntity(Product product){
        return modelMapper.map(product, ProductEntity.class);
    }
}
