package com.uade.tpo.marketplace.services.interfaces;

import java.util.List;
import com.uade.tpo.marketplace.entity.Category;

public interface CategoryService {
    List<Category> getAllCategories();
    Category getCategoryById(Long id); 
    Category saveCategory(Category category);
    void deleteCategory(Long id);     
}
