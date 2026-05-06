# API de Gestion d'un Blog (Articles & Commentaires)

> Projet 4 — Spring Boot 3.3.0 | Java 21 | PostgreSQL | Spring Data JPA | Lombok | Swagger UI

---

## Prérequis

| Outil | Version minimale |
|-------|-----------------|
| Java JDK | 21 |
| Maven | 3.8+ |
| Docker & Docker Compose | 24+ |

---

## Installation & Démarrage

### Étape 1 — Démarrer PostgreSQL

```bash
docker-compose up -d
```

### Étape 2 — Lancer l'API

```bash
mvn spring-boot:run
```

L'API démarre sur **http://localhost:8080**

Au premier démarrage, 3 articles et 3 commentaires de démonstration sont insérés automatiquement.

---

## Documentation & Tests — Swagger UI

```
http://localhost:8080/swagger-ui.html
```

---

## Endpoints de l'API

### Articles

| Méthode | URL | Description |
|---------|-----|-------------|
| `POST` | `/api/articles` | Créer un article |
| `GET` | `/api/articles` | Lister tous les articles |
| `GET` | `/api/articles?author=Signey` | Filtrer les articles par auteur |
| `GET` | `/api/articles/{id}` | Obtenir un article avec ses commentaires |
| `PUT` | `/api/articles/{id}` | Mettre à jour un article |
| `DELETE` | `/api/articles/{id}` | Supprimer un article (et ses commentaires) |

### Commentaires (URLs imbriquées)

| Méthode | URL | Description |
|---------|-----|-------------|
| `POST` | `/api/articles/{articleId}/comments` | Ajouter un commentaire |
| `GET` | `/api/articles/{articleId}/comments` | Lister les commentaires d'un article |
| `DELETE` | `/api/articles/{articleId}/comments/{commentId}` | Supprimer un commentaire |

---

## Exemples de requêtes

### Créer un article

```json
POST /api/articles
{
  "title": "Mon premier article",
  "content": "Contenu de mon article sur Spring Boot...",
  "author": "Signey Guela"
}
```

### Ajouter un commentaire sur l'article 1

```json
POST /api/articles/1/comments
{
  "content": "Excellent article, merci !",
  "author": "Lionel Guela"
}
```

### Obtenir l'article 1 avec tous ses commentaires

```
GET /api/articles/1
```

**Réponse :**
```json
{
  "id": 1,
  "title": "Introduction à Spring Boot",
  "content": "Spring Boot est un framework...",
  "author": "Signey Guela",
  "publishedAt": "2025-04-15T10:00:00",
  "createdAt": "2025-04-15T10:00:00",
  "updatedAt": "2025-04-15T10:00:00",
  "comments": [
    {
      "id": 1,
      "content": "Excellent article !",
      "author": "Lionel Guela",
      "createdAt": "2025-04-15T10:05:00",
      "articleId": 1
    }
  ]
}
```

### Filtrer les articles par auteur

```
GET /api/articles?author=Signey
```

### Mettre à jour uniquement le titre

```json
PUT /api/articles/1
{
  "title": "Introduction complète à Spring Boot 3"
}
```

---

## Modèle de données

```
articles
├── id              BIGSERIAL PRIMARY KEY
├── title           VARCHAR NOT NULL
├── content         TEXT NOT NULL
├── author          VARCHAR
├── published_at    TIMESTAMP
├── created_at      TIMESTAMP
└── updated_at      TIMESTAMP

comments
├── id              BIGSERIAL PRIMARY KEY
├── content         TEXT NOT NULL
├── author          VARCHAR
├── created_at      TIMESTAMP
└── article_id      BIGINT REFERENCES articles(id)  ← clé étrangère
```

**Relation :** `Article (1) ←→ (N) Comment`  
La suppression d'un article supprime automatiquement tous ses commentaires (`CascadeType.ALL`).

---

## Configuration de la base de données

| Paramètre | Valeur |
|-----------|--------|
| Hôte | `localhost` |
| Port | `55432` |
| Base de données | `blog_db` |
| Utilisateur | `blog_user` |
| Mot de passe | `blog@1234` |

---

## Architecture du projet (MVC)

```
src/main/java/com/projet/blog/
├── controller/        → Couche présentation (ArticleController, CommentController)
├── service/           → Couche métier (ArticleService, CommentService)
├── repository/        → Couche persistance (ArticleRepository, CommentRepository)
├── entity/            → Entités JPA (Article, Comment)
├── dto/               → Objets de transfert (Java records dans BlogDto)
├── exception/         → Gestion centralisée des erreurs
└── config/            → Configuration (OpenApiConfig, DataSeeder)
```

---

## Arrêter les services

```bash
docker-compose down        # Arrêter PostgreSQL
docker-compose down -v     # Arrêter + supprimer les données (reset complet)
```

---

## Stack Technologique

- **Java 21**
- **Spring Boot 3.3.0**
- **Spring Data JPA** (relation OneToMany / ManyToOne)
- **PostgreSQL 16** (persistance)
- **Lombok** (réduction du boilerplate)
- **SpringDoc OpenAPI 2.5.0** (Swagger UI)
- **Docker Compose** (environnement PostgreSQL)
