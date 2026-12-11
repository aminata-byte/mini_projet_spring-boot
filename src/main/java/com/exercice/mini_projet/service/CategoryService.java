package com.exercice.mini_projet.service;

import com.exercice.mini_projet.entity.Category;
import com.exercice.mini_projet.entity.Book;
import com.exercice.mini_projet.repository.CategoryRepository;
import com.exercice.mini_projet.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class CategoryService {

    @Autowired
    private CategoryRepository categoryRepository;

    @Autowired
    private BookRepository bookRepository;

    // 🔹 Récupérer toutes les catégories
    public List<Category> getAllCategories() {
        return categoryRepository.findAll();
    }

    // 🔹 Enregistrer une catégorie
    public Category saveCategory(Category category) {
        return categoryRepository.save(category);
    }

    // 🔹 Récupérer une catégorie par id
    public Optional<Category> getCategoryById(Long id) {
        return categoryRepository.findById(id);
    }

    // 🔹 Mettre à jour une catégorie
    public Category updateCategory(Long id, Category categoryDetails) {
        Optional<Category> optionalCategory = categoryRepository.findById(id);
        if (optionalCategory.isPresent()) {
            Category category = optionalCategory.get();
            category.setName(categoryDetails.getName());
            return categoryRepository.save(category);
        } else {
            return null; // ou lever une exception
        }
    }

    // 🔹 Supprimer une catégorie (vérifie les livres associés)
    @Transactional
    public void deleteCategory(Long id) {
        List<Book> books = bookRepository.findByCategoryId(id);
        if (!books.isEmpty()) {
            throw new RuntimeException(
                    "Impossible de supprimer cette catégorie : des livres y sont associés !");
        }
        categoryRepository.deleteById(id);
    }
}
