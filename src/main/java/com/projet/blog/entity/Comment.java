package com.projet.blog.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "comments")
@Getter
@Setter
public class Comment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String content;

    @Column(name = "author")
    private String author;

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    // Relation : plusieurs commentaires appartiennent à un article
    // @JsonIgnore n'est pas nécessaire car on utilise des DTOs (pas de sérialisation directe de l'entité)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "article_id", nullable = false)
    private Article article;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
    }
}
