package com.task_mp.mediaportal.service;

import com.task_mp.mediaportal.document.CommentDocument;
import com.task_mp.mediaportal.document.CommentReply;
import com.task_mp.mediaportal.document.ContentType;
import com.task_mp.mediaportal.dto.CommentRequest;
import com.task_mp.mediaportal.dto.CommentResponse;
import com.task_mp.mediaportal.dto.ReplyRequest;
import com.task_mp.mediaportal.dto.ReplyResponse;
import com.task_mp.mediaportal.exception.ResourceNotFoundException;
import com.task_mp.mediaportal.repository.ArticleRepository;
import com.task_mp.mediaportal.repository.CommentRepository;
import com.task_mp.mediaportal.repository.PodcastRepository;
import com.task_mp.mediaportal.repository.VideoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class CommentService {
    private final CommentRepository commentRepository;
    private final ArticleRepository articleRepository;
    private final VideoRepository videoRepository;
    private final PodcastRepository podcastRepository;

    public CommentResponse createComment(CommentRequest request) {
        verifyContentExists(request.contentType(), request.contentId());

        CommentDocument comment = CommentDocument.builder()
                .contentType(request.contentType())
                .contentId(request.contentId())
                .author(request.author())
                .text(request.text())
                .createdAt(LocalDateTime.now())
                .metadata(request.metadata() != null ? new HashMap<>(request.metadata()) : new HashMap<>())
                .build();

        return toResponse(commentRepository.save(comment));
    }

    public CommentResponse addReply(String commentId, ReplyRequest request) {
        CommentDocument comment = commentRepository.findById(commentId)
                .orElseThrow(() -> new ResourceNotFoundException("Комментарий с id " + commentId + " не найден"));

        CommentReply reply = CommentReply.builder()
                .id(UUID.randomUUID().toString())
                .author(request.author())
                .text(request.text())
                .createdAt(LocalDateTime.now())
                .metadata(request.metadata() != null ? new HashMap<>(request.metadata()) : new HashMap<>())
                .build();

        if (request.parentReplyId() == null || request.parentReplyId().isBlank()) {
            comment.getReplies().add(reply);
        } else {
            boolean added = addNestedReply(comment.getReplies(), request.parentReplyId(), reply);
            if (!added) {
                throw new ResourceNotFoundException("Родительский ответ с id " + request.parentReplyId() + " не найден");
            }
        }

        return toResponse(commentRepository.save(comment));
    }

    public List<CommentResponse> getCommentsTree(ContentType contentType, Long contentId) {
        return commentRepository
                .findByContentTypeAndContentIdOrderByCreatedAtAsc(contentType, contentId)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public void deleteComment(String commentId) {
        if (!commentRepository.existsById(commentId)) {
            throw new ResourceNotFoundException("Комментарий с id " + commentId + " не найден");
        }
        commentRepository.deleteById(commentId);
    }

    private void verifyContentExists(ContentType type, Long id) {
        boolean exists = switch (type) {
            case ARTICLE -> articleRepository.existsById(id);
            case VIDEO -> videoRepository.existsById(id);
            case PODCAST -> podcastRepository.existsById(id);
        };
        if (!exists) {
            throw new ResourceNotFoundException("Контент " + type + " с id " + id + " не найден");
        }
    }

    private boolean addNestedReply(List<CommentReply> replies, String parentReplyId, CommentReply newReply) {
        for (CommentReply current : replies) {
            if (parentReplyId.equals(current.getId())) {
                current.getReplies().add(newReply);
                return true;
            }
            if (addNestedReply(current.getReplies(), parentReplyId, newReply)) {
                return true;
            }
        }
        return false;
    }

    private CommentResponse toResponse(CommentDocument doc) {
        List<ReplyResponse> replyResponses = doc.getReplies().stream()
                .map(this::toReplyResponse)
                .toList();
        return new CommentResponse(
                doc.getId(),
                doc.getContentType(),
                doc.getContentId(),
                doc.getAuthor(),
                doc.getText(),
                doc.getCreatedAt(),
                doc.getMetadata(),
                replyResponses
        );
    }

    private ReplyResponse toReplyResponse(CommentReply reply) {
        List<ReplyResponse> nested = reply.getReplies().stream()
                .map(this::toReplyResponse)
                .toList();
        return new ReplyResponse(
                reply.getId(),
                reply.getAuthor(),
                reply.getText(),
                reply.getCreatedAt(),
                reply.getMetadata(),
                nested
        );
    }
}
