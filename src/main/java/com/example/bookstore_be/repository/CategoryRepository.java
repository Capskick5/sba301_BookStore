package com.example.bookstore_be.repository;


import com.example.bookstore_be.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category, Long> {
}
