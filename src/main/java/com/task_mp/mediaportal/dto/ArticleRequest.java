package com.task_mp.mediaportal.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;

public record ArticleRequest(
        @NotBlank(message = "Заголовок обязателен!") String title,
        @NotBlank(message = "Текст статьи обязателен!") String content,
        @NotBlank(message = "Автор обязателен!") String author,
        @NotNull(message = "Дата публикации обязательна!") LocalDateTime publicationDate
) {}
