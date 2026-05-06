package com.projet.blog.controller;

import com.projet.blog.dto.BlogDto;
import com.projet.blog.service.ArticleService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/articles")
@Tag(name = "Articles", description = "CRUD des articles du blog")
public class ArticleController {

    private final ArticleService articleService;

    public ArticleController(ArticleService articleService) {
        this.articleService = articleService;
    }

    @PostMapping
    @Operation(
        summary = "Créer un article",
        description = "Publie un nouvel article avec un titre, un contenu et un auteur optionnel."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Article créé avec succès"),
            @ApiResponse(responseCode = "400", description = "Données invalides")
    })
    @io.swagger.v3.oas.annotations.parameters.RequestBody(
        description = "Données de l'article",
        required = true,
        content = @Content(
            schema = @Schema(implementation = BlogDto.CreateArticleRequest.class),
            examples = @ExampleObject(
                name = "Exemple",
                value = """
                    {
                      "title": "Introduction à Spring Boot",
                      "content": "Spring Boot est un framework Java qui simplifie le développement d'applications. Il permet de créer des APIs REST rapidement grâce à sa configuration automatique.",
                      "author": "Signey Guela"
                    }
                    """
            )
        )
    )
    public ResponseEntity<BlogDto.ArticleResponse> createArticle(
            @Valid @RequestBody BlogDto.CreateArticleRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(articleService.createArticle(request));
    }

    @GetMapping
    @Operation(
        summary = "Lister tous les articles",
        description = "Retourne tous les articles triés par date de publication décroissante. " +
                      "Filtrage optionnel par auteur avec le paramètre `author`."
    )
    @ApiResponse(responseCode = "200", description = "Liste des articles retournée")
    public ResponseEntity<List<BlogDto.ArticleResponse>> getAllArticles(
            @Parameter(description = "Filtrer par nom d'auteur (recherche partielle insensible à la casse)")
            @RequestParam(required = false) String author) {
        return ResponseEntity.ok(articleService.getAllArticles(author));
    }

    @GetMapping("/{id}")
    @Operation(
        summary = "Obtenir un article par ID",
        description = "Retourne l'article avec **tous ses commentaires** associés."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Article trouvé avec ses commentaires"),
            @ApiResponse(responseCode = "404", description = "Article introuvable")
    })
    public ResponseEntity<BlogDto.ArticleWithCommentsResponse> getArticleById(
            @PathVariable Long id) {
        return ResponseEntity.ok(articleService.getArticleById(id));
    }

    @PutMapping("/{id}")
    @Operation(
        summary = "Mettre à jour un article",
        description = "Modifie le titre, le contenu ou l'auteur d'un article. Seuls les champs fournis sont mis à jour."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Article mis à jour"),
            @ApiResponse(responseCode = "404", description = "Article introuvable")
    })
    public ResponseEntity<BlogDto.ArticleResponse> updateArticle(
            @PathVariable Long id,
            @RequestBody BlogDto.UpdateArticleRequest request) {
        return ResponseEntity.ok(articleService.updateArticle(id, request));
    }

    @DeleteMapping("/{id}")
    @Operation(
        summary = "Supprimer un article",
        description = "Supprime définitivement l'article et **tous ses commentaires** associés (cascade)."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Article supprimé"),
            @ApiResponse(responseCode = "404", description = "Article introuvable")
    })
    public ResponseEntity<Void> deleteArticle(@PathVariable Long id) {
        articleService.deleteArticle(id);
        return ResponseEntity.noContent().build();
    }
}
