package com.dev.hexagonal_commerce_system.domain.service;

import com.dev.hexagonal_commerce_system.application.ports.input.*;
import com.dev.hexagonal_commerce_system.application.ports.output.CategoryOutputPort;
import com.dev.hexagonal_commerce_system.domain.model.Category;
import lombok.AllArgsConstructor;

import java.util.List;
@AllArgsConstructor
public class CategoryService implements CreateCategoryUseCase, GetCategoryUseCase, DeleteCategoryUseCase,
        UpdateCategoryUseCase {
    private final CategoryOutputPort categoryOutputPort;

    @Override
    public Boolean deleteCategory(Long id) {
        return categoryOutputPort.deleteCategory(id);
    }

    @Override
    public List<Category> getCategories() {
        return categoryOutputPort.getCategories();
    }

    @Override
    public Category getCategory(Long id) {
        return categoryOutputPort.getCategory(id);
    }

    @Override
    public Category updateCategory(Long id, String name) {
        return categoryOutputPort.updateCategory(id, name);
    }

    @Override
    public Category addCategory(String name) {
        if(name == null || name.isBlank()){
            throw new IllegalArgumentException("Category name cannot be empty");
        }

        return categoryOutputPort.addCategory(name.trim());
    }
}
