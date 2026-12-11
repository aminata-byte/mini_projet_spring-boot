package com.exercice.mini_projet.controller;

import com.exercice.mini_projet.entity.Book;
import com.exercice.mini_projet.entity.Category;
import com.exercice.mini_projet.service.BookService;
import com.exercice.mini_projet.service.CategoryService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/books")
public class BookController {

    @Autowired
    private BookService bookService;

    @Autowired
    private CategoryService categoryService;

    // 🔹 Formulaire ajout livre
    @GetMapping("/new")
    public String showBookForm(Model model) {
        model.addAttribute("book", new Book());
        model.addAttribute("categories", categoryService.getAllCategories());
        return "book-form";
    }

    // 🔹 Créer un livre
    @PostMapping
    public String createBook(@Valid @ModelAttribute("book") Book book,
                             BindingResult result,
                             Model model) {
        if (result.hasErrors()) {
            model.addAttribute("categories", categoryService.getAllCategories());
            return "book-form";
        }

        if (book.getCategory() != null && book.getCategory().getId() != null) {
            Category fullCategory = categoryService.getCategoryById(book.getCategory().getId())
                    .orElse(null);
            book.setCategory(fullCategory);
        }

        bookService.createBook(book);
        return "redirect:/books";
    }

    // 🔹 Formulaire édition
    @GetMapping("/edit/{id}")
    public String showEditBookForm(@PathVariable Long id, Model model) {
        Book book = bookService.getBookById(id)
                .orElseThrow(() -> new IllegalArgumentException("Livre non trouvé pour l'ID : " + id));
        model.addAttribute("book", book);
        model.addAttribute("categories", categoryService.getAllCategories());
        return "book-form";
    }

    // 🔹 Modifier un livre
    @PostMapping("/update/{id}")
    public String updateBook(@PathVariable Long id,
                             @Valid @ModelAttribute("book") Book book,
                             BindingResult result,
                             Model model) {
        if (result.hasErrors()) {
            model.addAttribute("categories", categoryService.getAllCategories());
            return "book-form";
        }

        if (book.getCategory() != null && book.getCategory().getId() != null) {
            Category fullCategory = categoryService.getCategoryById(book.getCategory().getId())
                    .orElse(null);
            book.setCategory(fullCategory);
        }

        bookService.updateBook(id, book);
        return "redirect:/books";
    }

    // 🔹 Liste des livres
    @GetMapping
    public String listBooks(@RequestParam(required = false) Long categoryId,
                            @RequestParam(required = false) String searchTerm,
                            Model model) {
        if (searchTerm != null && !searchTerm.isEmpty()) {
            model.addAttribute("books", bookService.getBooksBySearchTerm(searchTerm));
            model.addAttribute("selectedCategory", null);
        } else if (categoryId != null) {
            model.addAttribute("books", bookService.getBooksByCategory(categoryId));
            model.addAttribute("selectedCategory", categoryService.getCategoryById(categoryId).orElse(null));
        } else {
            model.addAttribute("books", bookService.getAllBooks());
            model.addAttribute("selectedCategory", null);
        }
        model.addAttribute("categories", categoryService.getAllCategories());
        model.addAttribute("searchTerm", searchTerm);
        return "books";
    }

    // 🔹 Supprimer un livre
    @PostMapping("/delete/{id}")
    public String deleteBook(@PathVariable Long id) {
        bookService.deleteBook(id);
        return "redirect:/books";
    }

    // 🔹 Voir les détails d’un livre
    @GetMapping("/{id}")
    public String viewBook(@PathVariable Long id, Model model) {
        Book book = bookService.getBookById(id)
                .orElseThrow(() -> new IllegalArgumentException("Livre introuvable avec id : " + id));

        model.addAttribute("book", book);
        return "book-details"; // templates/book-details.html
    }
}
