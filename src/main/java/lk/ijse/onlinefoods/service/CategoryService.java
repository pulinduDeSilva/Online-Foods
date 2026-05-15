package lk.ijse.onlinefoods.service;

import java.util.List;

import lk.ijse.onlinefoods.entities.Category;

public interface CategoryService {
    Category createCategory(String adminId, Category category);
    Category updateCategory(String adminId, Long categoryId, Category category);
    void deleteCategory(String adminId, Long categoryId);
    Category getCategoryById(Long categoryId);
    List<Category> getAllCategories();
}
