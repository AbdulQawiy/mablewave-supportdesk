package com.mablewave.ticketing.mapper;

import com.mablewave.ticketing.dto.request.CategoryRequest;
import com.mablewave.ticketing.dto.response.CategoryResponse;
import com.mablewave.ticketing.entity.Category;
import org.springframework.stereotype.Component;

@Component
public class CategoryMapper {

    public Category toEntity(CategoryRequest request) {

        Category category = new Category();

        category.setName(request.getName());
        category.setDescription(request.getDescription());
        category.setActive(request.isActive());

        return category;
    }

    public CategoryResponse toResponse(Category category) {

        CategoryResponse response = new CategoryResponse();

        response.setId(category.getId());
        response.setName(category.getName());
        response.setDescription(category.getDescription());
        response.setActive(category.isActive());
        response.setCreatedAt(category.getCreatedAt());
        response.setUpdatedAt(category.getUpdatedAt());

        return response;
    }

    public void updateEntity(CategoryRequest request, Category category) {

        category.setName(request.getName());
        category.setDescription(request.getDescription());
        category.setActive(request.isActive());
    }
}