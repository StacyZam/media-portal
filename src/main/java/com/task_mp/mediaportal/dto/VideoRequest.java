package com.task_mp.mediaportal.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import org.hibernate.validator.constraints.URL;

public record VideoRequest(
        @NotBlank(message = "Заголовок обязателен!") String title,
        @NotBlank(message = "URL обязателен!") @URL(message = "Некорректный URL!") String url,
        @NotNull @Positive(message = "Длительность должна быть больше 0!") Integer durationSeconds
) {}
