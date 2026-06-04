package com.dev.hexagonal_commerce_system.application.ports.input;

import com.dev.hexagonal_commerce_system.domain.model.Category;

public interface UpdateCategoryUseCase {
    Category updateCategory(Long id, String name);
}
