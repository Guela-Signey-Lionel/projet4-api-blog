package com.projet.blog.controller;

import com.projet.blog.dto.BlogDto;
import com.projet.blog.service.CommentService;
import io.swagger.v3.oas.annotations.Operation;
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
@RequestMapping("/api/articles/{articleId}/comments")
@Tag(name = "Commentaires", description = "Gestion des commentaires par article")
public class CommentController {

    private final CommentService commentService;

    public CommentController(CommentService commentService) {
        this.commentService = commentService;
    }

    @PostMapping
    @Operation(
        summary = "Ajouter un commentaire",
        description = "Ajoute un commentaire sur un article spécifique identifié par son ID."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Commentaire ajouté"),
            @ApiResponse(responseCode = "400", description = "Données invalides"),
            @ApiResponse(responseCode = "404", description = "Article introuvable")
    })
    @io.swagger.v3.oas.annotations.parameters.RequestBody(
        description = "Données du commentaire",
        required = true,
        content = @Content(
            schema = @Schema(implementation = BlogDto.CreateCommentRequest.class),
            examples = @ExampleObject(
                name = "Exemple",
                value = """
                    {
                      "content": "Excellent article, très bien expliqué ! Merci pour ce partage.",
                      "author": "Lionel Guela"
                    }
                    """
            )
        )
    )
    public ResponseEntity<BlogDto.CommentResponse> addComment(
            @PathVariable Long articleId,
            @Valid @RequestBody BlogDto.CreateCommentRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(commentService.addComment(articleId, request));
    }

    @GetMapping
    @Operation(
        summary = "Lister les commentaires d'un article",
        description = "Retourne tous les commentaires associés à un article, triés par date croissante."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Commentaires retournés"),
            @ApiResponse(responseCode = "404", description = "Article introuvable")
    })
    public ResponseEntity<List<BlogDto.CommentResponse>> getCommentsByArticle(
            @PathVariable Long articleId) {
        return ResponseEntity.ok(commentService.getCommentsByArticle(articleId));
    }

    @DeleteMapping("/{commentId}")
    @Operation(
        summary = "Supprimer un commentaire",
        description = "Supprime un commentaire spécifique appartenant à l'article donné."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Commentaire supprimé"),
            @ApiResponse(responseCode = "404", description = "Article ou commentaire introuvable")
    })
    public ResponseEntity<Void> deleteComment(
            @PathVariable Long articleId,
            @PathVariable Long commentId) {
        commentService.deleteComment(articleId, commentId);
        return ResponseEntity.noContent().build();
    }
}
