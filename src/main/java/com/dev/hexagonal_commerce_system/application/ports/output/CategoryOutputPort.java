package com.dev.hexagonal_commerce_system.application.ports.output;

import com.dev.hexagonal_commerce_system.domain.model.Category;

import java.util.List;

public interface CategoryOutputPort {
    Category addCategory(String name) ;

    List<Category> getCategories();
    Boolean deleteCategory(Long id);

    Category updateCategory(Long id, String name);

    Category getCategory(Long id);
}
