package com.carlinchow.expenseTracker.transaction;

import com.carlinchow.expenseTracker.category.model.dto.CategoryResponse;

import java.time.LocalDate;

public interface TransactionDto {
    Long getId();
    LocalDate getDate();
    Float getAmount();
    String getDescription();
    String getTransactionType();
    CategoryResponse getCategory();
}
