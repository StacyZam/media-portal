package com.task_mp.mediaportal.repository;

import com.task_mp.mediaportal.entity.Video;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VideoRepository extends JpaRepository<Video, Long> {
}
