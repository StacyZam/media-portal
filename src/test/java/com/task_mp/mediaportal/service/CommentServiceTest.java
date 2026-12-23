package com.task_mp.mediaportal.service;

import com.task_mp.mediaportal.document.CommentDocument;
import com.task_mp.mediaportal.document.CommentReply;
import com.task_mp.mediaportal.document.ContentType;
import com.task_mp.mediaportal.dto.CommentRequest;
import com.task_mp.mediaportal.dto.ReplyRequest;
import com.task_mp.mediaportal.exception.ResourceNotFoundException;
import com.task_mp.mediaportal.repository.ArticleRepository;
import com.task_mp.mediaportal.repository.CommentRepository;
import com.task_mp.mediaportal.repository.PodcastRepository;
import com.task_mp.mediaportal.repository.VideoRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CommentServiceTest {

    @Mock private CommentRepository commentRepository;
    @Mock private ArticleRepository articleRepository;
    @Mock private VideoRepository videoRepository;
    @Mock private PodcastRepository podcastRepository;

    @InjectMocks
    private CommentService commentService;

    @Test
    void createComment_ShouldSaveWithFlexibleMetadata() {
        when(articleRepository.existsById(1L)).thenReturn(true);
        when(commentRepository.save(any(CommentDocument.class))).thenAnswer(inv -> {
            CommentDocument doc = inv.getArgument(0);
            doc.setId("mongo-id-1");
            return doc;
        });

        var request = new CommentRequest(
                ContentType.ARTICLE, 1L, "Анна", "Хорошая статья",
                Map.of("device", "mobile", "rating", 5)
        );

        var response = commentService.createComment(request);

        assertEquals("mongo-id-1", response.id());
        assertEquals(5, response.metadata().get("rating"));
    }

    @Test
    void addReply_ShouldAddNestedReplyToExistingReply() {
        CommentReply firstReply = CommentReply.builder()
                .id("reply-1").author("Иван").text("Спасибо")
                .createdAt(LocalDateTime.now()).replies(new ArrayList<>()).build();

        CommentDocument comment = CommentDocument.builder()
                .id("c-1").contentType(ContentType.ARTICLE).contentId(1L)
                .author("Анна").text("Комментарий").createdAt(LocalDateTime.now())
                .replies(new ArrayList<>(List.of(firstReply))).build();

        when(commentRepository.findById("c-1")).thenReturn(Optional.of(comment));
        when(commentRepository.save(any(CommentDocument.class))).thenAnswer(inv -> inv.getArgument(0));

        var replyReq = new ReplyRequest("reply-1", "Анна", "Вложенный ответ", Map.of("verified", true));
        var result = commentService.addReply("c-1", replyReq);

        assertEquals(1, result.replies().size());
        assertEquals(1, result.replies().get(0).replies().size());
        assertEquals("Вложенный ответ", result.replies().get(0).replies().get(0).text());
    }

    @Test
    void createComment_ShouldThrowNotFound_WhenContentMissing() {
        when(videoRepository.existsById(404L)).thenReturn(false);

        var request = new CommentRequest(ContentType.VIDEO, 404L, "Иван", "Текст", null);
        assertThrows(ResourceNotFoundException.class, () -> commentService.createComment(request));
    }
}
