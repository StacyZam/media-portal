package com.task_mp.mediaportal.document;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.CompoundIndex;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Document(collection = "comments")
@CompoundIndex(name = "content_idx", def = "{'contentType': 1, 'contentId': 1}")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class CommentDocument {
    @Id
    private String id;

    private ContentType contentType;
    private Long contentId;
    private String author;
    private String text;
    private LocalDateTime createdAt;

    @Builder.Default
    private Map<String, Object> metadata = new HashMap<>();

    @Builder.Default
    private List<CommentReply> replies = new ArrayList<>();
}
