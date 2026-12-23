package com.task_mp.mediaportal.service;

import com.task_mp.mediaportal.dto.EpisodeRequest;
import com.task_mp.mediaportal.dto.EpisodeResponse;
import com.task_mp.mediaportal.dto.PodcastRequest;
import com.task_mp.mediaportal.dto.PodcastResponse;
import com.task_mp.mediaportal.entity.Podcast;
import com.task_mp.mediaportal.entity.PodcastEpisode;
import com.task_mp.mediaportal.exception.ResourceNotFoundException;
import com.task_mp.mediaportal.repository.PodcastRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PodcastService {
    private final PodcastRepository podcastRepository;

    @Transactional(readOnly = true)
    public List<PodcastResponse> getAll() {
        return podcastRepository.findAll().stream().map(this::toResponse).toList();
    }

    @Transactional(readOnly = true)
    public PodcastResponse getById(Long id) {
        Podcast podcast = podcastRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Подкаст с id " + id + " не найден"));
        return toResponse(podcast);
    }

    @Transactional
    public PodcastResponse create(PodcastRequest request) {
        Podcast podcast = Podcast.builder().title(request.title()).build();
        if (request.episodes() != null) {
            for (EpisodeRequest ep : request.episodes()) {
                podcast.getEpisodes().add(toEpisodeEntity(ep, podcast));
            }
        }
        return toResponse(podcastRepository.save(podcast));
    }

    @Transactional
    public PodcastResponse update(Long id, PodcastRequest request) {
        Podcast podcast = podcastRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Подкаст с id " + id + " не найден"));
        podcast.setTitle(request.title());
        if (request.episodes() != null) {
            podcast.getEpisodes().clear();
            for (EpisodeRequest ep : request.episodes()) {
                podcast.getEpisodes().add(toEpisodeEntity(ep, podcast));
            }
        }
        return toResponse(podcastRepository.save(podcast));
    }

    @Transactional
    public PodcastResponse addEpisode(Long podcastId, EpisodeRequest epRequest) {
        Podcast podcast = podcastRepository.findById(podcastId)
                .orElseThrow(() -> new ResourceNotFoundException("Подкаст с id " + podcastId + " не найден"));
        podcast.getEpisodes().add(toEpisodeEntity(epRequest, podcast));
        return toResponse(podcastRepository.save(podcast));
    }

    @Transactional
    public void delete(Long id) {
        if (!podcastRepository.existsById(id)) {
            throw new ResourceNotFoundException("Подкаст с id " + id + " не найден");
        }
        podcastRepository.deleteById(id);
    }

    private PodcastEpisode toEpisodeEntity(EpisodeRequest req, Podcast podcast) {
        return PodcastEpisode.builder()
                .podcast(podcast)
                .episodeNumber(req.episodeNumber())
                .title(req.title())
                .audioUrl(req.audioUrl())
                .durationSeconds(req.durationSeconds())
                .build();
    }

    private PodcastResponse toResponse(Podcast p) {
        List<EpisodeResponse> eps = p.getEpisodes().stream()
                .map(e -> new EpisodeResponse(e.getId(), e.getEpisodeNumber(), e.getTitle(), e.getAudioUrl(), e.getDurationSeconds()))
                .toList();
        return new PodcastResponse(p.getId(), p.getTitle(), eps);
    }
}
