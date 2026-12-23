package com.task_mp.mediaportal.repository;

import com.task_mp.mediaportal.entity.PodcastEpisode;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PodcastEpisodeRepository extends JpaRepository<PodcastEpisode, Long> {
}
