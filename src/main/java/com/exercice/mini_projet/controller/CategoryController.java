package com.exercice.mini_projet.controller;

import com.exercice.mini_projet.entity.Category;
import com.exercice.mini_projet.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class CategoryController {

    @Autowired
    private CategoryService categoryService;

    // 🔹 Liste des catégories accessible via /categories
    @GetMapping("/categories")
    public String listCategories(Model model) {
        model.addAttribute("categories", categoryService.getAllCategories());
        return "categories"; // templates/categories.html
    }

    // 🔹 Formulaire ajout catégorie
    @GetMapping("/categories/add")
    public String showAddForm(Model model) {
        model.addAttribute("category", new Category());
        return "categories/add"; // templates/categories/add.html
    }

    // 🔹 Enregistrer catégorie
    @PostMapping("/categories/add")
    public String saveCategory(Category category) {
        categoryService.saveCategory(category);
        return "redirect:/categories";
    }

    // 🔹 Formulaire édition catégorie
    @GetMapping("/categories/edit/{id}")
    public String showEditForm(@PathVariable("id") Long id, Model model) {
        Category category = categoryService.getCategoryById(id)
                .orElse(null); // gère l'absence de catégorie
        if (category == null) {
            return "redirect:/categories"; // si id inexistant
        }
        model.addAttribute("category", category);
        return "categories/edit"; // templates/categories/edit.html
    }

    // 🔹 Mettre à jour catégorie
    @PostMapping("/categories/edit/{id}")
    public String updateCategory(@PathVariable("id") Long id, Category category) {
        categoryService.updateCategory(id, category);
        return "redirect:/categories";
    }

    // 🔹 Supprimer catégorie (optionnel)
    @GetMapping("/categories/delete/{id}")
    public String deleteCategory(@PathVariable("id") Long id) {
        categoryService.deleteCategory(id);
        return "redirect:/categories";
    }
}
