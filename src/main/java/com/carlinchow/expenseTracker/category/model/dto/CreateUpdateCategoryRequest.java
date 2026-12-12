package com.carlinchow.expenseTracker.category.model.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CreateUpdateCategoryRequest(
        @NotBlank(message = "Category name is required")
        @Size(max = 25, message = "Category name cannot exceed 25 characters")
        String name
) {}