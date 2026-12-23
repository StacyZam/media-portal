package com.task_mp.mediaportal.dto;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

public record ReplyResponse(
        String id,
        String author,
        String text,
        LocalDateTime createdAt,
        Map<String, Object> metadata,
        List<ReplyResponse> replies
) {}
