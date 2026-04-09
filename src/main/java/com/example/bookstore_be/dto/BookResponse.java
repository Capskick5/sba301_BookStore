package com.example.bookstore_be.dto;

import lombok.Data;

@Data
public class BookResponse {
    private Long id;
    private String title;
    private String author;
    private Double price;
    private Integer stockQuantity;
    private Long categoryId;
    private String categoryName;
}