package com.task_mp.mediaportal.dto;

public record VideoResponse(
        Long id,
        String title,
        String url,
        Integer durationSeconds
) {}
