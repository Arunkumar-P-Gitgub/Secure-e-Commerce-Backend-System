package com.example.Secure_E_Commerce_Backend_System.Service.Category;

import com.example.Secure_E_Commerce_Backend_System.Model.Category;

import java.util.List;

public interface ICategoryService {
    Category getCategoryById(Long id);
    Category getCategoryByName(String name);
    List<Category> getCategories();
    Category addCategory(Category category);
    Category updateCategory(Category category,Long id);
    void deleteCategoryById(Long id);
}
