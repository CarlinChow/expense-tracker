package com.carlinchow.expenseTracker.category;

import com.carlinchow.expenseTracker.category.model.CategoryEntity;
import com.carlinchow.expenseTracker.category.model.CategoryMapper;
import com.carlinchow.expenseTracker.category.model.dto.CategoryResponse;
import com.carlinchow.expenseTracker.category.model.dto.CreateUpdateCategoryRequest;
import com.carlinchow.expenseTracker.user.UserEntity;
import org.springframework.http.HttpStatus;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

@Service
@Transactional
public class CategoryService {
    private final CategoryRepository repository;
    private final CategoryMapper mapper;

    @Autowired
    public CategoryService(CategoryRepository repository, CategoryMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Transactional(readOnly = true)
    public List<CategoryResponse> getCategoriesByUserId(Long userId) {
        return mapper.toResponseList(repository.findAllByUserId(userId));
    }

    public void createNewCategory(CreateUpdateCategoryRequest createRequest, UserEntity userEntity) {
        String name = createRequest.name();
        Optional<CategoryEntity> optCategory = this.repository.findByNameAndUser(name, userEntity);
        if(optCategory.isPresent()){
            throw new ResponseStatusException(HttpStatus.CONFLICT, "You already have a category: " + name + " with the same name");
        }
        CategoryEntity category = new CategoryEntity(name, userEntity);
        this.repository.save(category);
    }

    public void deleteCategory(Long categoryId, Long userId) {
        Optional<CategoryEntity> optionalCategory = this.repository.findById(categoryId);
        if(optionalCategory.isEmpty()){
            return;
        }
        if(!Objects.equals(optionalCategory.get().getUser().getId(), userId)){
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "User does not have authorization to delete this category");
        }
        this.repository.deleteById(categoryId);
    }

    public void updateCategory(Long categoryId, CreateUpdateCategoryRequest updateCategoryRequest, Long userId) {
        Optional<CategoryEntity> optionalCategory = this.repository.findById(categoryId);
        if(optionalCategory.isEmpty()){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Category with id: " + categoryId + " does not exist");
        }
        CategoryEntity category = optionalCategory.get();
        if(!Objects.equals(category.getUser().getId(), userId)){
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "User does not have the authorization to modify this category");
        }
        category.setName(updateCategoryRequest.name());
    }
}

