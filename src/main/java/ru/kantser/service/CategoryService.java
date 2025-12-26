// src/main/java/com/example/service/CategoryService.java (уже был пример, но полный)
package ru.kantser.service;

import ru.kantser.model.Category;
import ru.kantser.repository.CategoryRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryService {
    private final CategoryRepository repository;

    public CategoryService(CategoryRepository repository) {
        this.repository = repository;
    }

    public List<Category> getAll() {
        return repository.findAll();
    }

    public Category add(Category category) {
        return repository.save(category);
    }

    public Category findById(Long id) {
        return repository.findById(id).orElse(null);
    }

    // delete, update
}