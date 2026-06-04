package com.dev.hexagonal_commerce_system.infrastructure.adapters.output.persistence.mapper;

import com.dev.hexagonal_commerce_system.domain.model.Category;
import com.dev.hexagonal_commerce_system.domain.model.Product;
import com.dev.hexagonal_commerce_system.infrastructure.adapters.output.persistence.entity.CategoryEntity;
import com.dev.hexagonal_commerce_system.infrastructure.adapters.output.persistence.entity.ProductEntity;
import lombok.AllArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

@Component
@AllArgsConstructor
public class CategoryMapper {
    private final ModelMapper modelMapper;

    public Category toCategory(CategoryEntity categoryEntity){
        return modelMapper.map(categoryEntity, Category.class);
    }

    public CategoryEntity toCategoryEntity(Category category){
        return modelMapper.map(category, CategoryEntity.class);
    }
}
