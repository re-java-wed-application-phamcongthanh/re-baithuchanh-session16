package com.example.baithuchanhsession16.service;

import com.example.baithuchanhsession16.entity.Category;
import com.example.baithuchanhsession16.repository.CategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryService {
    private final CategoryRepository categoryRepository;

    public List<Category> findAll() {
        return categoryRepository.findAll();
    }

    public Category findById(Long id) {
        return categoryRepository.findById(id).orElse(null);
    }

    public Category save(Category category) {
        return categoryRepository.save(category);
    }

    public void deleteById(Long id) throws Exception {
        Category category = findById(id);
        if (category != null && !category.getProducts().isEmpty()) {
            throw new Exception("Cannot delete category with existing products.");
        }
        categoryRepository.deleteById(id);
    }
}
