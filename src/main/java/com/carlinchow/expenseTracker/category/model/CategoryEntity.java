package com.carlinchow.expenseTracker.category.model;

import com.carlinchow.expenseTracker.user.UserEntity;
import jakarta.persistence.*;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

@Entity
@Table(name = "category")
public class CategoryEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @OnDelete(action = OnDeleteAction.CASCADE)
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false)
    private UserEntity userEntity;

    public CategoryEntity(){}

    public CategoryEntity(String name, UserEntity userEntity){
        this.name = name;
        this.userEntity = userEntity;
    }

    public Long getId(){
        return this.id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public UserEntity getUser() {
        return userEntity;
    }

    public void setUser(UserEntity userEntity){
        this.userEntity = userEntity;
    }

    @Override
    public String toString() {
        return "CategoryEntity[id=" + id + ", name='" + name + "', user=" + userEntity + "]";
    }
}


