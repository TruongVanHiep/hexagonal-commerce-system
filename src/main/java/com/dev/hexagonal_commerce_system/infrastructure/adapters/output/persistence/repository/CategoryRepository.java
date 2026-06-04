package com.dev.hexagonal_commerce_system.infrastructure.adapters.output.persistence.repository;

import com.dev.hexagonal_commerce_system.infrastructure.adapters.output.persistence.entity.CategoryEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CategoryRepository extends JpaRepository<CategoryEntity, Long> {

}
