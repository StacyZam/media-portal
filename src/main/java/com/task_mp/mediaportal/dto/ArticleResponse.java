package com.task_mp.mediaportal.dto;

import java.time.LocalDateTime;

public record ArticleResponse(
        Long id,
        String title,
        String content,
        String author,
        LocalDateTime publicationDate
) {}
