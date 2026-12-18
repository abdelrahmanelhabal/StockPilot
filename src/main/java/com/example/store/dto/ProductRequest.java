package com.example.store.dto;

import jakarta.validation.constraints.*;

public record ProductRequest(
        @NotBlank(message = "name is required")
        @Size(max = 255, message = "name must be at most 255 characters")
        String name,

        @NotNull(message = "price is required")
        @Positive(message = "price must be greater than 0")
        Integer price,

        @NotNull(message = "stock is required")
        @PositiveOrZero(message = "stock must be 0 or more")
        Integer stock,

        @NotNull(message = "categoryId is required")
        Long categoryId,

        @NotNull(message = "supplierId is required")
        Long supplierId
) {
}
