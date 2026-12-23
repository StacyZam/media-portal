package com.task_mp.mediaportal.repository;

import com.task_mp.mediaportal.entity.Article;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ArticleRepository extends JpaRepository<Article, Long> {
}
