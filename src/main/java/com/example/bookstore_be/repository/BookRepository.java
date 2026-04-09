package com.example.bookstore_be.repository;

import com.example.bookstore_be.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookRepository extends JpaRepository<Book, Long> {
}
