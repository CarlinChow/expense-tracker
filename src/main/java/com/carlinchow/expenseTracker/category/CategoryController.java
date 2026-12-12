package com.carlinchow.expenseTracker.category;

import com.carlinchow.expenseTracker.category.model.dto.CreateUpdateCategoryRequest;
import com.carlinchow.expenseTracker.category.model.dto.CategoryResponse;
import com.carlinchow.expenseTracker.user.UserEntity;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "/api/category")
public class CategoryController {
    private final CategoryService service;

    @Autowired
    public CategoryController(CategoryService service) {
        this.service = service;
    }

    @GetMapping
    public List<CategoryResponse> getCategories(@AuthenticationPrincipal UserEntity userEntity) {
        return this.service.getCategoriesByUserId(userEntity.getId());
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public void createCategory(@Valid @RequestBody CreateUpdateCategoryRequest createCategoryRequest, @AuthenticationPrincipal UserEntity userEntity){
        this.service.createNewCategory(createCategoryRequest, userEntity);
    }

    @DeleteMapping(path = "/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteCategory(@PathVariable("id") Long categoryId, @AuthenticationPrincipal UserEntity userEntity){
        this.service.deleteCategory(categoryId, userEntity.getId());
    }

    @PutMapping(path = "/{id}")
    public void updateCategory(@PathVariable("id") Long categoryId, @Valid @RequestBody CreateUpdateCategoryRequest updateCategoryRequest, @AuthenticationPrincipal UserEntity userEntity){
        this.service.updateCategory(categoryId, updateCategoryRequest, userEntity.getId());
    }
}
