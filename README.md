# 📚 BookApp - Application de Gestion de Livres

Une application web complète de gestion de livres développée avec Spring Boot, incluant l'authentification, l'autorisation par rôles et une interface utilisateur moderne avec Thymeleaf.

## 🚀 Fonctionnalités

### Authentification et Sécurité

- Connexion sécurisée avec Spring Security
- Gestion des rôles (UTILISATEUR, ADMINISTRATEUR)
- Sessions utilisateur avec déconnexion
- Protection CSRF et encodage BCrypt des mots de passe

### Gestion des Livres

- Affichage de la liste des livres avec pagination
- Ajout, modification et suppression de livres
- Recherche par titre ou auteur
- Catégorisation des livres

### Administration

- Tableau de bord administrateur avec statistiques
- Gestion des utilisateurs (consultation)
- Accès à la console H2 pour le développement
- Interface dédiée aux administrateurs

### Interface Utilisateur

- Design responsive avec Bootstrap 5
- Navigation intuitive avec indicateurs de page active
- Messages d'erreur et de succès contextuels
- Thèmes visuels cohérents

## 🛠 Technologies Utilisées

- **Backend**: Spring Boot 3.5.4
- **Sécurité**: Spring Security 6.5.2
- **Base de données**: H2 (en mémoire)
- **ORM**: Spring Data JPA / Hibernate
- **Template Engine**: Thymeleaf 3.1.3
- **Frontend**: Bootstrap 5.3.0, Font Awesome 6.0.0
- **Build**: Maven

## 📋 Prérequis

- Java 17 ou supérieur
- Maven 3.6 ou supérieur

## 🚀 Installation et Exécution

### 1. Cloner le projet

```bash
git clone [URL_DU_PROJET]
cd mini-projet
```

### 2. Compiler et lancer l'application

```bash
./mvnw spring-boot:run
```

### 3. Accéder à l'application

- **URL principale**: http://localhost:8082
- **Console H2**: http://localhost:8082/h2-console

## 👥 Comptes de Test

L'application initialise automatiquement deux comptes utilisateur :

### Utilisateur Standard

- **Username**: `user`
- **Password**: `password`
- **Rôle**: ROLE_USER
- **Permissions**:
  - Consulter les livres et catégories
  - Ajouter des livres et catégories
  - Modifier ses propres données

### Administrateur

- **Username**: `admin`
- **Password**: `admin`
- **Rôle**: ROLE_ADMIN
- **Permissions**:
  - Toutes les permissions utilisateur
  - Accès au tableau de bord d'administration
  - Gestion des utilisateurs
  - Accès à la console de base de données

## 🗄 Configuration Base de Données

### Base H2 (Développement)

- **URL JDBC**: `jdbc:h2:mem:bookdb`
- **Username**: `sa`
- **Password**: _(vide)_
- **Driver**: `org.h2.Driver`

### Console H2

Accessible à http://localhost:8082/h2-console avec les paramètres ci-dessus.

## 📊 Structure du Projet

```
src/
├── main/
│   ├── java/com/exercice/mini_projet/
│   │   ├── controller/          # Contrôleurs REST et MVC
│   │   ├── entity/              # Entités JPA
│   │   ├── repository/          # Repositories Spring Data
│   │   ├── service/             # Services métier
│   │   ├── SecurityConfig.java  # Configuration Spring Security
│   │   └── DataInitializer.java # Initialisation des données
│   └── resources/
│       ├── templates/           # Templates Thymeleaf
│       │   ├── admin/          # Templates d'administration
│       │   └── fragments/      # Fragments réutilisables
│       └── application.properties
```

## 🔐 Sécurité

### Restrictions d'Accès

- **Pages publiques**: Accueil, login, ressources statiques
- **Pages utilisateur**: `/books/**` - Accessible aux utilisateurs authentifiés
- **Pages admin**: `/admin/**` - Réservé aux administrateurs
- **Console H2**: `/h2-console/**` - Développement uniquement

### Fonctionnalités de Sécurité

- Protection CSRF (désactivée pour H2 Console)
- Encodage BCrypt des mots de passe
- Sessions sécurisées avec timeout automatique
- Headers de sécurité configurés

## 🎨 Interface Utilisateur

### Pages Principales

1. **Accueil** (`/`) - Page d'accueil avec navigation
2. **Connexion** (`/login`) - Formulaire de connexion personnalisé
3. **Liste des livres** (`/books`) - Affichage et gestion des livres
4. **Catégories** (`/categories`) - Gestion des catégories
5. **Administration** (`/admin`) - Tableau de bord administrateur

### Composants Réutilisables

- Header avec navigation responsive
- Footer avec informations de copyright
- Messages d'alertes contextuels
- Formulaires avec validation côté client

## 🚦 API Endpoints

### Authentification

- `GET /login` - Page de connexion
- `POST /login` - Traitement de la connexion
- `POST /logout` - Déconnexion

### Livres

- `GET /books` - Liste des livres
- `GET /books/new` - Formulaire d'ajout
- `POST /books` - Création d'un livre
- `GET /books/{id}/edit` - Formulaire de modification
- `PUT /books/{id}` - Mise à jour d'un livre
- `DELETE /books/{id}` - Suppression d'un livre

### Administration

- `GET /admin` - Tableau de bord
- `GET /admin/users` - Gestion des utilisateurs

## 🧪 Tests

### Tests Manuels

1. **Authentification**

   - Connexion avec comptes valides/invalides
   - Déconnexion et redirection
   - Accès aux pages selon les rôles

2. **Gestion des Livres**

   - CRUD complet sur les livres
   - Recherche et filtrage
   - Validation des formulaires

3. **Administration**
   - Accès restreint aux administrateurs
   - Affichage des statistiques
   - Navigation dans l'interface admin

## 🔧 Configuration

### Port de l'Application

Par défaut configuré sur le port `8082`. Modifiable dans `application.properties`:

```properties
server.port=8082
```

### Base de Données

Configuration H2 en mémoire pour le développement. Pour la production, modifier :

```properties
spring.datasource.url=jdbc:h2:mem:bookdb
spring.datasource.username=sa
spring.datasource.password=
```

## 📝 Développement

### Ajout de Nouvelles Fonctionnalités

1. Créer les entités JPA dans `/entity`
2. Implémenter les repositories dans `/repository`
3. Développer les services dans `/service`
4. Créer les contrôleurs dans `/controller`
5. Ajouter les templates Thymeleaf dans `/templates`

### Bonnes Pratiques

- Utiliser `@PreAuthorize` pour les restrictions fines
- Valider les données avec Bean Validation
- Séparer la logique métier dans les services
- Utiliser les fragments Thymeleaf pour la réutilisabilité

## 🐛 Dépannage

### Problèmes Courants

- **Erreur 403**: Vérifier les rôles utilisateur et les restrictions d'accès
- **Templates non trouvés**: Vérifier l'emplacement des fichiers dans `/templates`
- **Base de données vide**: S'assurer que `DataInitializer` s'exécute correctement

### Logs

Activer les logs détaillés dans `application.properties`:

```properties
logging.level.org.springframework.security=DEBUG
logging.level.org.hibernate.SQL=DEBUG
```

## 📄 Licence

Ce projet est développé à des fins éducatives dans le cadre d'un apprentissage de Spring Boot et Spring Security.

## 👨‍💻 Auteur

Développé comme projet d'apprentissage des technologies Spring Boot modernes.

---

_Application développée avec Spring Boot 3.5.4 - Dernière mise à jour: Septembre 2025_
