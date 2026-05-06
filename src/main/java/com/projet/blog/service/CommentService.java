package com.projet.blog.service;

import com.projet.blog.dto.BlogDto;
import com.projet.blog.entity.Article;
import com.projet.blog.entity.Comment;
import com.projet.blog.exception.CommentNotFoundException;
import com.projet.blog.repository.CommentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class CommentService {

    private final CommentRepository commentRepository;
    private final ArticleService articleService;

    public CommentService(CommentRepository commentRepository, ArticleService articleService) {
        this.commentRepository = commentRepository;
        this.articleService = articleService;
    }

    public BlogDto.CommentResponse addComment(Long articleId, BlogDto.CreateCommentRequest request) {
        // Vérifie que l'article existe
        Article article = articleService.findById(articleId);

        Comment comment = new Comment();
        comment.setContent(request.content());
        comment.setAuthor(request.author());
        comment.setArticle(article);

        return toResponse(commentRepository.save(comment));
    }

    @Transactional(readOnly = true)
    public List<BlogDto.CommentResponse> getCommentsByArticle(Long articleId) {
        // Vérifie que l'article existe
        articleService.findById(articleId);
        return commentRepository.findByArticleId(articleId).stream()
                .map(this::toResponse)
                .toList();
    }

    public void deleteComment(Long articleId, Long commentId) {
        // Vérifie que l'article existe
        articleService.findById(articleId);

        if (!commentRepository.existsByIdAndArticleId(commentId, articleId)) {
            throw new CommentNotFoundException(commentId, articleId);
        }
        commentRepository.deleteById(commentId);
    }

    // ---- Helper ----

    private BlogDto.CommentResponse toResponse(Comment comment) {
        return new BlogDto.CommentResponse(
                comment.getId(),
                comment.getContent(),
                comment.getAuthor(),
                comment.getCreatedAt() != null ? comment.getCreatedAt().toString() : null,
                comment.getArticle().getId()
        );
    }
}
