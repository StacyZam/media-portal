package com.task_mp.mediaportal.document;

import lombok.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class CommentReply {
    private String id;
    private String author;
    private String text;
    private LocalDateTime createdAt;

    @Builder.Default
    private Map<String, Object> metadata = new HashMap<>();

    @Builder.Default
    private List<CommentReply> replies = new ArrayList<>();
}
