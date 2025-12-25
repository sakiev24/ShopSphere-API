package com.example.shopsphereapi.service;

import com.example.shopsphereapi.dto.request.CategoryRequest;
import com.example.shopsphereapi.dto.response.CategoryResponse;
import java.util.List;

public interface CategoryService {
    CategoryResponse createCategory(CategoryRequest request);
    CategoryResponse updateCategory(Long id, CategoryRequest request);
    void deleteCategory(Long id);
    CategoryResponse getCategoryById(Long id);
    List<CategoryResponse> getAllCategories();
    List<CategoryResponse> getSubcategories(Long parentId);
}