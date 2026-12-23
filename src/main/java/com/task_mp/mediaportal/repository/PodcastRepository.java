package com.task_mp.mediaportal.repository;

import com.task_mp.mediaportal.entity.Podcast;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PodcastRepository extends JpaRepository<Podcast, Long> {
}
