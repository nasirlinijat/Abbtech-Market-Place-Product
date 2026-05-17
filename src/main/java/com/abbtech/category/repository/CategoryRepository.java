package com.abbtech.category.repository;

import com.abbtech.category.model.Category;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface CategoryRepository extends JpaRepository<Category, Long> {

  Optional<Category> findByName(String name);

  List<Category> findByParentId(Integer parentId);
}
