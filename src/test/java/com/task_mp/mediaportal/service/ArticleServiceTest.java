package com.task_mp.mediaportal.service;

import com.task_mp.mediaportal.entity.Article;
import com.task_mp.mediaportal.exception.ResourceNotFoundException;
import com.task_mp.mediaportal.repository.ArticleRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ArticleServiceTest {

    @Mock
    private ArticleRepository articleRepository;

    @InjectMocks
    private ArticleService articleService;

    @Test
    void getById_ShouldReturnArticle_WhenExists() {
        Article article = Article.builder()
                .id(1L).title("Java 17").content("Текст").author("Иван")
                .publicationDate(LocalDateTime.now()).build();
        when(articleRepository.findById(1L)).thenReturn(Optional.of(article));

        var result = articleService.getById(1L);

        assertEquals("Java 17", result.title());
    }

    @Test
    void getById_ShouldThrowNotFound_WhenMissing() {
        when(articleRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> articleService.getById(99L));
    }
}
