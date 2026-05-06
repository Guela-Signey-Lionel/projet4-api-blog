package com.projet.blog.repository;

import com.projet.blog.entity.Comment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CommentRepository extends JpaRepository<Comment, Long> {

    // Tous les commentaires d'un article, triés par date
    @Query("SELECT c FROM Comment c WHERE c.article.id = :articleId ORDER BY c.createdAt ASC")
    List<Comment> findByArticleId(@Param("articleId") Long articleId);

    // Vérifier qu'un commentaire appartient bien à un article donné
    @Query("SELECT COUNT(c) > 0 FROM Comment c WHERE c.id = :commentId AND c.article.id = :articleId")
    boolean existsByIdAndArticleId(@Param("commentId") Long commentId,
                                   @Param("articleId") Long articleId);
}
