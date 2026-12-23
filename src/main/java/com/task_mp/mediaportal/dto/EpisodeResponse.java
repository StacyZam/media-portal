package com.task_mp.mediaportal.dto;

public record EpisodeResponse(
        Long id,
        Integer episodeNumber,
        String title,
        String audioUrl,
        Integer durationSeconds
) {}
