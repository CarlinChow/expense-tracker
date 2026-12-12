package com.carlinchow.expenseTracker.category;

import com.carlinchow.expenseTracker.category.model.CategoryEntity;
import com.carlinchow.expenseTracker.user.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CategoryRepository extends JpaRepository<CategoryEntity, Long> {
    List<CategoryEntity> findAllByUserId(Long userId);

    Optional<CategoryEntity> findByNameAndUser(String name, UserEntity userEntity);
}
