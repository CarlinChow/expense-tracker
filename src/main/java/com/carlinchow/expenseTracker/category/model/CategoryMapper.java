package com.carlinchow.expenseTracker.category.model;

import com.carlinchow.expenseTracker.category.model.dto.CategoryResponse;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface CategoryMapper {
    CategoryResponse toResponse(CategoryEntity category);

    List<CategoryResponse> toResponseList(List<CategoryEntity> categoryList);
}
