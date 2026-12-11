package com.exercice.mini_projet.repository;

import com.exercice.mini_projet.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BookRepository extends JpaRepository<Book, Long> {

    // Recherche par début de nom d'auteur
    List<Book> findByAuthorStartingWithIgnoreCase(String author);

    // Recherche générale par titre ou auteur
    List<Book> findByTitleContainingIgnoreCaseOrAuthorContainingIgnoreCase(String title, String author);

    // Recherche par catégorie
    List<Book> findByCategoryId(Long categoryId);

    // Recherche par année de publication
    List<Book> findByPublicationYear(Integer publicationYear);
}
