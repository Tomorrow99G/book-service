package com.example.bookservice.dto;

public record BookResponseDto(
        Long id,
        String title,
        String author,
        int publicationYear) {
}
