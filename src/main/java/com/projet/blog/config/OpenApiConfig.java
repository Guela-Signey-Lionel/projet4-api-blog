package com.projet.blog.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("API de Gestion d'un Blog")
                        .description("""
                                API REST pour gérer un blog avec des articles et des commentaires.
                                
                                **Modèle de données :**
                                - Un **Article** possède un titre, un contenu, un auteur et une date de publication.
                                - Un **Commentaire** est rattaché à un article via sa clé étrangère `article_id`.
                                - La suppression d'un article supprime automatiquement tous ses commentaires (cascade).
                                
                                **URLs imbriquées :**
                                - Les commentaires sont accessibles via `/api/articles/{articleId}/comments`
                                """)
                        .version("1.0.0")
                        .contact(new Contact()
                                .name("Projet 4 - Spring Boot")
                                .email("contact@exemple.com")));
    }
}
