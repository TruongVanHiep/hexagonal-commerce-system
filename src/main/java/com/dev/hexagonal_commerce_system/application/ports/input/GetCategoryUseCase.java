package com.dev.hexagonal_commerce_system.application.ports.input;

import com.dev.hexagonal_commerce_system.domain.model.Category;

import java.util.List;

public interface GetCategoryUseCase {
    List<Category> getCategories();

    Category getCategory(Long id);
}
