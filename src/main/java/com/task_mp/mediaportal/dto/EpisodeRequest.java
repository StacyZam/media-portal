package com.task_mp.mediaportal.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import org.hibernate.validator.constraints.URL;

public record EpisodeRequest(
        @NotNull @Positive(message = "Номер эпизода должен быть больше 0!") Integer episodeNumber,
        @NotBlank(message = "Заголовок эпизода обязателен!") String title,
        @NotBlank(message = "URL аудиофайла обязателен!") @URL(message = "Некорректный URL!") String audioUrl,
        @NotNull @Positive(message = "Длительность должна быть больше 0!") Integer durationSeconds
) {}
