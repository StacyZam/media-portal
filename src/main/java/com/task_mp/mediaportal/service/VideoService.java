package com.task_mp.mediaportal.service;

import com.task_mp.mediaportal.dto.VideoRequest;
import com.task_mp.mediaportal.dto.VideoResponse;
import com.task_mp.mediaportal.entity.Video;
import com.task_mp.mediaportal.exception.ResourceNotFoundException;
import com.task_mp.mediaportal.repository.VideoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class VideoService {
    private final VideoRepository videoRepository;

    public List<VideoResponse> getAll() {
        return videoRepository.findAll().stream().map(this::toResponse).toList();
    }

    public VideoResponse getById(Long id) {
        Video video = videoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Видео с id " + id + " не найдено"));
        return toResponse(video);
    }

    @Transactional
    public VideoResponse create(VideoRequest request) {
        Video video = Video.builder()
                .title(request.title())
                .url(request.url())
                .durationSeconds(request.durationSeconds())
                .build();
        return toResponse(videoRepository.save(video));
    }

    @Transactional
    public VideoResponse update(Long id, VideoRequest request) {
        Video video = videoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Видео с id " + id + " не найдено"));
        video.setTitle(request.title());
        video.setUrl(request.url());
        video.setDurationSeconds(request.durationSeconds());
        return toResponse(videoRepository.save(video));
    }

    @Transactional
    public void delete(Long id) {
        if (!videoRepository.existsById(id)) {
            throw new ResourceNotFoundException("Видео с id " + id + " не найдено");
        }
        videoRepository.deleteById(id);
    }

    private VideoResponse toResponse(Video v) {
        return new VideoResponse(v.getId(), v.getTitle(), v.getUrl(), v.getDurationSeconds());
    }
}
