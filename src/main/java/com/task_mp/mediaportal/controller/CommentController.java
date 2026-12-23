package com.task_mp.mediaportal.controller;

import com.task_mp.mediaportal.document.ContentType;
import com.task_mp.mediaportal.dto.CommentRequest;
import com.task_mp.mediaportal.dto.CommentResponse;
import com.task_mp.mediaportal.dto.ReplyRequest;
import com.task_mp.mediaportal.service.CommentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/comments")
@RequiredArgsConstructor
public class CommentController {
    private final CommentService commentService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CommentResponse createComment(@Valid @RequestBody CommentRequest request) {
        return commentService.createComment(request);
    }

    @PostMapping("/{commentId}/replies")
    @ResponseStatus(HttpStatus.CREATED)
    public CommentResponse addReply(@PathVariable String commentId, @Valid @RequestBody ReplyRequest request) {
        return commentService.addReply(commentId, request);
    }

    @GetMapping
    public List<CommentResponse> getCommentsTree(
            @RequestParam ContentType contentType,
            @RequestParam Long contentId
    ) {
        return commentService.getCommentsTree(contentType, contentId);
    }

    @DeleteMapping("/{commentId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteComment(@PathVariable String commentId) {
        commentService.deleteComment(commentId);
    }
}
