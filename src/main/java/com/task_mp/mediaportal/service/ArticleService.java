package com.task_mp.mediaportal.service;

import com.task_mp.mediaportal.dto.ArticleRequest;
import com.task_mp.mediaportal.dto.ArticleResponse;
import com.task_mp.mediaportal.entity.Article;
import com.task_mp.mediaportal.exception.ResourceNotFoundException;
import com.task_mp.mediaportal.repository.ArticleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ArticleService {
    private final ArticleRepository articleRepository;

    public List<ArticleResponse> getAll() {
        return articleRepository.findAll().stream().map(this::toResponse).toList();
    }

    public ArticleResponse getById(Long id) {
        Article article = articleRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Статья с id " + id + " не найдена"));
        return toResponse(article);
    }

    @Transactional
    public ArticleResponse create(ArticleRequest request) {
        Article article = Article.builder()
                .title(request.title())
                .content(request.content())
                .author(request.author())
                .publicationDate(request.publicationDate())
                .build();
        return toResponse(articleRepository.save(article));
    }

    @Transactional
    public ArticleResponse update(Long id, ArticleRequest request) {
        Article article = articleRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Статья с id " + id + " не найдена"));
        article.setTitle(request.title());
        article.setContent(request.content());
        article.setAuthor(request.author());
        article.setPublicationDate(request.publicationDate());
        return toResponse(articleRepository.save(article));
    }

    @Transactional
    public void delete(Long id) {
        if (!articleRepository.existsById(id)) {
            throw new ResourceNotFoundException("Статья с id " + id + " не найдена");
        }
        articleRepository.deleteById(id);
    }

    private ArticleResponse toResponse(Article a) {
        return new ArticleResponse(a.getId(), a.getTitle(), a.getContent(), a.getAuthor(), a.getPublicationDate());
    }
}
