package com.exercice.mini_projet.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Le titre est obligatoire")
    @Size(min = 2, max = 100, message = "Le titre doit contenir entre 2 et 100 caractères")
    private String title;

    @NotBlank(message = "L’auteur est obligatoire")
    @Size(min = 2, max = 100, message = "L’auteur doit contenir entre 2 et 100 caractères")
    private String author;

    @Min(value = 1000, message = "L’année doit être supérieure ou égale à 1000")
    @Max(value = 2100, message = "L’année ne peut pas dépasser 2100")
    @Column(name = "publication_year")
    private Integer publicationYear;

    @Pattern(regexp = "^(\\d{10}|\\d{13})$", message = "L’ISBN doit contenir 10 ou 13 chiffres")
    private String isbn;

    @ManyToOne
    @JoinColumn(name = "category_id", nullable = true)
    private Category category;
}
