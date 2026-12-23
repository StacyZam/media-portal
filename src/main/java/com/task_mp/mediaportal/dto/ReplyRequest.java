package com.task_mp.mediaportal.dto;

import jakarta.validation.constraints.NotBlank;

import java.util.Map;

public record ReplyRequest(
        String parentReplyId,
        @NotBlank(message = "Автор обязателен!") String author,
        @NotBlank(message = "Текст ответа обязателен!") String text,
        Map<String, Object> metadata
) {}
