package com.projet.blog.config;

import com.projet.blog.entity.Article;
import com.projet.blog.entity.Comment;
import com.projet.blog.repository.ArticleRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Insère des données de démonstration uniquement si la table est vide.
 */
@Configuration
public class DataSeeder {

    @Bean
    public CommandLineRunner seedData(ArticleRepository articleRepository) {
        return args -> {
            if (articleRepository.count() == 0) {

                // --- Article 1 ---
                Article article1 = new Article();
                article1.setTitle("Introduction à Spring Boot");
                article1.setContent("""
                        Spring Boot est un framework Java open-source qui simplifie la création d'applications
                        basées sur Spring. Il élimine la majeure partie de la configuration boilerplate grâce
                        à son système d'auto-configuration intelligent. Avec Spring Boot, vous pouvez créer
                        des applications prêtes pour la production en quelques minutes.
                        """);
                article1.setAuthor("Signey Guela");

                Comment c1 = new Comment();
                c1.setContent("Excellent article ! Très accessible pour les débutants.");
                c1.setAuthor("Lionel Guela");
                c1.setArticle(article1);

                Comment c2 = new Comment();
                c2.setContent("J'aurais aimé plus de détails sur l'auto-configuration.");
                c2.setAuthor("Akisch Guela");
                c2.setArticle(article1);

                article1.getComments().add(c1);
                article1.getComments().add(c2);

                // --- Article 2 ---
                Article article2 = new Article();
                article2.setTitle("Spring Data JPA — Gestion des relations");
                article2.setContent("""
                        Spring Data JPA facilite la persistance des données en Java grâce à des abstractions
                        simples. Les relations OneToMany et ManyToOne permettent de modéliser des associations
                        entre entités directement en Java. Cet article explore les bonnes pratiques pour éviter
                        les problèmes classiques comme le N+1 query problem.
                        """);
                article2.setAuthor("Presley Guela");

                Comment c3 = new Comment();
                c3.setContent("Merci pour les exemples concrets sur le fetch LAZY vs EAGER !");
                c3.setAuthor("Signey Guela");
                c3.setArticle(article2);

                article2.getComments().add(c3);

                // --- Article 3 (sans commentaires) ---
                Article article3 = new Article();
                article3.setTitle("Documenter une API avec Swagger et SpringDoc");
                article3.setContent("""
                        SpringDoc OpenAPI est la solution moderne pour documenter vos APIs Spring Boot.
                        Elle génère automatiquement une interface Swagger UI à partir de vos annotations.
                        Dans cet article, nous verrons comment personnaliser la documentation avec des
                        exemples de requêtes et des descriptions détaillées.
                        """);
                article3.setAuthor("Signey Guela");

                articleRepository.save(article1);
                articleRepository.save(article2);
                articleRepository.save(article3);

                System.out.println("✅ Données de démonstration insérées (3 articles, 3 commentaires).");
            } else {
                System.out.println("ℹ️  Base de données déjà peuplée, seed ignoré.");
            }
        };
    }
}
