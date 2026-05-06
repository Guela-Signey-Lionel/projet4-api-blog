package com.projet.blog.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;

import java.util.List;

public class BlogDto {

    // ==================== ARTICLE ====================

    public record CreateArticleRequest(
            @NotBlank(message = "Le titre est obligatoire")
            @Schema(description = "Titre de l'article", example = "Introduction à Spring Boot")
            String title,

            @NotBlank(message = "Le contenu est obligatoire")
            @Schema(description = "Contenu de l'article", example = "Spring Boot est un framework Java...")
            String content,

            @Schema(description = "Nom de l'auteur", example = "Signey Guela")
            String author
    ) {}

    public record UpdateArticleRequest(
            @Schema(description = "Nouveau titre de l'article", example = "Spring Boot 3 — Guide complet")
            String title,

            @Schema(description = "Nouveau contenu de l'article")
            String content,

            @Schema(description = "Nom de l'auteur", example = "Sigeny Guela")
            String author
    ) {}

    public record ArticleResponse(
            @Schema(description = "Identifiant de l'article", example = "1")
            Long id,

            @Schema(description = "Titre de l'article", example = "Introduction à Spring Boot")
            String title,

            @Schema(description = "Contenu de l'article")
            String content,

            @Schema(description = "Auteur de l'article", example = "Signey Guela")
            String author,

            @Schema(description = "Date de publication")
            String publishedAt,

            @Schema(description = "Date de création")
            String createdAt,

            @Schema(description = "Date de dernière mise à jour")
            String updatedAt,

            @Schema(description = "Nombre de commentaires")
            int commentCount
    ) {}

    public record ArticleWithCommentsResponse(
            @Schema(description = "Identifiant de l'article", example = "1")
            Long id,

            @Schema(description = "Titre de l'article")
            String title,

            @Schema(description = "Contenu de l'article")
            String content,

            @Schema(description = "Auteur de l'article")
            String author,

            @Schema(description = "Date de publication")
            String publishedAt,

            @Schema(description = "Date de création")
            String createdAt,

            @Schema(description = "Date de dernière mise à jour")
            String updatedAt,

            @Schema(description = "Liste des commentaires")
            List<CommentResponse> comments
    ) {}

    // ==================== COMMENTAIRE ====================

    public record CreateCommentRequest(
            @NotBlank(message = "Le contenu du commentaire est obligatoire")
            @Schema(description = "Contenu du commentaire", example = "Excellent article, très bien expliqué !")
            String content,

            @Schema(description = "Nom de l'auteur du commentaire", example = "Lionel Guela")
            String author
    ) {}

    public record CommentResponse(
            @Schema(description = "Identifiant du commentaire", example = "1")
            Long id,

            @Schema(description = "Contenu du commentaire")
            String content,

            @Schema(description = "Auteur du commentaire")
            String author,

            @Schema(description = "Date de création du commentaire")
            String createdAt,

            @Schema(description = "Identifiant de l'article associé")
            Long articleId
    ) {}
}
