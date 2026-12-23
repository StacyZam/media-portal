package com.task_mp.mediaportal.dto;

import com.task_mp.mediaportal.document.ContentType;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

public record CommentResponse(
        String id,
        ContentType contentType,
        Long contentId,
        String author,
        String text,
        LocalDateTime createdAt,
        Map<String, Object> metadata,
        List<ReplyResponse> replies
) {}
