package com.task_mp.mediaportal.repository;

import com.task_mp.mediaportal.document.CommentDocument;
import com.task_mp.mediaportal.document.ContentType;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface CommentRepository extends MongoRepository<CommentDocument, String> {
    List<CommentDocument> findByContentTypeAndContentIdOrderByCreatedAtAsc(ContentType contentType, Long contentId);
}
