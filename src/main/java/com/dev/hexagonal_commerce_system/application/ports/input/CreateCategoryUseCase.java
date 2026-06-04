package com.dev.hexagonal_commerce_system.application.ports.input;

import com.dev.hexagonal_commerce_system.domain.model.Category;

import java.util.List;

public interface CreateCategoryUseCase {

    Category addCategory(String name) ;
}
