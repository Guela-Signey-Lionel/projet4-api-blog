package com.projet.blog.exception;

public class CommentNotFoundException extends RuntimeException {
    public CommentNotFoundException(Long id) {
        super("Commentaire introuvable avec l'id : " + id);
    }

    public CommentNotFoundException(Long commentId, Long articleId) {
        super("Commentaire " + commentId + " introuvable pour l'article " + articleId);
    }
}
