package com.exercice.mini_projet.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller // 👉 Indique que c’est un contrôleur MVC (qui renvoie des vues HTML via Thymeleaf)
public class HomeController {

    // 👉 Route pour la page d’accueil
    // Exemple : http://localhost:8080/
    @GetMapping("/")
    public String index() {
        // On retourne "index"
        // Spring Boot va automatiquement chercher un fichier : src/main/resources/templates/index.html
        return "index";
    }
}
