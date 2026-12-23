package com.task_mp.mediaportal.dto;

import com.task_mp.mediaportal.document.ContentType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.util.Map;

public record CommentRequest(
        @NotNull(message = "Тип контента обязателен (ARTICLE, VIDEO, PODCAST)!") ContentType contentType,
        @NotNull @Positive(message = "ID контента должен быть больше 0!") Long contentId,
        @NotBlank(message = "Автор обязателен!") String author,
        @NotBlank(message = "Текст комментария обязателен!") String text,
        Map<String, Object> metadata
) {}
