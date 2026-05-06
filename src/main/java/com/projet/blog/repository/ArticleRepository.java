package com.projet.blog.repository;

import com.projet.blog.entity.Article;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ArticleRepository extends JpaRepository<Article, Long> {

    // Tous les articles triés par date de publication décroissante
    @Query("SELECT a FROM Article a ORDER BY a.publishedAt DESC")
    List<Article> findAllOrderByPublishedAtDesc();

    // Article avec ses commentaires (évite le problème N+1)
    @Query("SELECT a FROM Article a LEFT JOIN FETCH a.comments WHERE a.id = :id")
    Optional<Article> findByIdWithComments(@Param("id") Long id);

    // Recherche par auteur
    @Query("SELECT a FROM Article a WHERE LOWER(a.author) LIKE LOWER(CONCAT('%', :author, '%')) ORDER BY a.publishedAt DESC")
    List<Article> findByAuthorContainingIgnoreCase(@Param("author") String author);
}
