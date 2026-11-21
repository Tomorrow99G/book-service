package com.example.bookservice.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record BookRequestDto(
        @NotBlank
        @Size(max = 200)
        String title,

        @NotBlank
        @Size(max = 30)
        String author,

        @Min(1)
        @Max(9999)
        int publicationYear
) {
}
