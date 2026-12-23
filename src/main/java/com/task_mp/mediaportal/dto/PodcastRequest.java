package com.task_mp.mediaportal.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import java.util.List;

public record PodcastRequest(
        @NotBlank(message = "Заголовок подкаста обязателен!") String title,
        @Valid List<EpisodeRequest> episodes
) {}
