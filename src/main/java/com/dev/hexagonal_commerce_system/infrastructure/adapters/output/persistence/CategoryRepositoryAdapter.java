package com.dev.hexagonal_commerce_system.infrastructure.adapters.output.persistence;

import com.dev.hexagonal_commerce_system.application.ports.output.CategoryOutputPort;
import com.dev.hexagonal_commerce_system.domain.model.Category;
import com.dev.hexagonal_commerce_system.infrastructure.adapters.output.persistence.entity.CategoryEntity;
import com.dev.hexagonal_commerce_system.infrastructure.adapters.output.persistence.mapper.CategoryMapper;
import com.dev.hexagonal_commerce_system.infrastructure.adapters.output.persistence.repository.CategoryRepository;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.experimental.FieldDefaults;

import java.util.List;

@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE,makeFinal = true)
public class CategoryRepositoryAdapter implements CategoryOutputPort {
    CategoryRepository categoryRepository;
    CategoryMapper mapper;
    @Override
    public Category addCategory(String name) {
        CategoryEntity categoryEntity = CategoryEntity.builder().name(name).build();
        categoryRepository.save(categoryEntity);
        return mapper.toCategory(categoryEntity);
    }

    @Override
    public List<Category> getCategories() {
        return categoryRepository.findAll().stream()
                .map(mapper::toCategory)
                .toList();
    }

    @Override
    public Boolean deleteCategory(Long id) {
        categoryRepository.deleteById(id);
        return true;
    }

    @Override
    public Category updateCategory(Long id, String name) {
        CategoryEntity categoryEntity = categoryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Category not found!"));
        categoryEntity.setName(name);
        categoryRepository.save(categoryEntity);
        return mapper.toCategory(categoryEntity);
    }

    @Override
    public Category getCategory(Long id) {
        CategoryEntity categoryEntity = categoryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Category not found!"));
        return mapper.toCategory(categoryEntity);
    }
}
