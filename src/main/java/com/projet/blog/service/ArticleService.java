package com.projet.blog.service;

import com.projet.blog.dto.BlogDto;
import com.projet.blog.entity.Article;
import com.projet.blog.exception.ArticleNotFoundException;
import com.projet.blog.repository.ArticleRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class ArticleService {

    private final ArticleRepository articleRepository;

    public ArticleService(ArticleRepository articleRepository) {
        this.articleRepository = articleRepository;
    }

    public BlogDto.ArticleResponse createArticle(BlogDto.CreateArticleRequest request) {
        Article article = new Article();
        article.setTitle(request.title());
        article.setContent(request.content());
        article.setAuthor(request.author());
        return toResponse(articleRepository.save(article));
    }

    @Transactional(readOnly = true)
    public List<BlogDto.ArticleResponse> getAllArticles(String author) {
        List<Article> articles;
        if (author != null && !author.isBlank()) {
            articles = articleRepository.findByAuthorContainingIgnoreCase(author);
        } else {
            articles = articleRepository.findAllOrderByPublishedAtDesc();
        }
        return articles.stream().map(this::toResponse).toList();
    }

    @Transactional(readOnly = true)
    public BlogDto.ArticleWithCommentsResponse getArticleById(Long id) {
        Article article = articleRepository.findByIdWithComments(id)
                .orElseThrow(() -> new ArticleNotFoundException(id));
        return toResponseWithComments(article);
    }

    public BlogDto.ArticleResponse updateArticle(Long id, BlogDto.UpdateArticleRequest request) {
        Article article = findById(id);

        if (request.title() != null && !request.title().isBlank()) {
            article.setTitle(request.title());
        }
        if (request.content() != null && !request.content().isBlank()) {
            article.setContent(request.content());
        }
        if (request.author() != null) {
            article.setAuthor(request.author());
        }

        return toResponse(articleRepository.save(article));
    }

    public void deleteArticle(Long id) {
        if (!articleRepository.existsById(id)) {
            throw new ArticleNotFoundException(id);
        }
        // CascadeType.ALL supprime automatiquement les commentaires associés
        articleRepository.deleteById(id);
    }

    // ---- Helpers ----

    Article findById(Long id) {
        return articleRepository.findById(id)
                .orElseThrow(() -> new ArticleNotFoundException(id));
    }

    private BlogDto.ArticleResponse toResponse(Article article) {
        return new BlogDto.ArticleResponse(
                article.getId(),
                article.getTitle(),
                article.getContent(),
                article.getAuthor(),
                article.getPublishedAt() != null ? article.getPublishedAt().toString() : null,
                article.getCreatedAt() != null ? article.getCreatedAt().toString() : null,
                article.getUpdatedAt() != null ? article.getUpdatedAt().toString() : null,
                article.getComments().size()
        );
    }

    private BlogDto.ArticleWithCommentsResponse toResponseWithComments(Article article) {
        List<BlogDto.CommentResponse> comments = article.getComments().stream()
                .map(c -> new BlogDto.CommentResponse(
                        c.getId(),
                        c.getContent(),
                        c.getAuthor(),
                        c.getCreatedAt() != null ? c.getCreatedAt().toString() : null,
                        article.getId()
                ))
                .toList();

        return new BlogDto.ArticleWithCommentsResponse(
                article.getId(),
                article.getTitle(),
                article.getContent(),
                article.getAuthor(),
                article.getPublishedAt() != null ? article.getPublishedAt().toString() : null,
                article.getCreatedAt() != null ? article.getCreatedAt().toString() : null,
                article.getUpdatedAt() != null ? article.getUpdatedAt().toString() : null,
                comments
        );
    }
}
