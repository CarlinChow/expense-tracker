package com.carlinchow.expenseTracker.category;

import com.carlinchow.expenseTracker.category.model.dto.CreateUpdateCategoryRequest;
import com.carlinchow.expenseTracker.category.model.dto.CategoryResponse;
import com.carlinchow.expenseTracker.user.User;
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
    public List<CategoryResponse> getCategories(@AuthenticationPrincipal User user) {
        return this.service.getCategoriesByUserId(user.getId());
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public void createCategory(@Valid @RequestBody CreateUpdateCategoryRequest createCategoryRequest, @AuthenticationPrincipal User user){
        this.service.createNewCategory(createCategoryRequest, user);
    }

    @DeleteMapping(path = "/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteCategory(@PathVariable("id") Long categoryId, @AuthenticationPrincipal User user){
        this.service.deleteCategory(categoryId, user.getId());
    }

    @PutMapping(path = "/{id}")
    public void updateCategory(@PathVariable("id") Long categoryId, @Valid @RequestBody CreateUpdateCategoryRequest updateCategoryRequest, @AuthenticationPrincipal User user){
        this.service.updateCategory(categoryId, updateCategoryRequest, user.getId());
    }
}
