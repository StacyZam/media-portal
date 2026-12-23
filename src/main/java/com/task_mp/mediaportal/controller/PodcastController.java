package com.task_mp.mediaportal.controller;

import com.task_mp.mediaportal.dto.EpisodeRequest;
import com.task_mp.mediaportal.dto.PodcastRequest;
import com.task_mp.mediaportal.dto.PodcastResponse;
import com.task_mp.mediaportal.service.PodcastService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/podcasts")
@RequiredArgsConstructor
public class PodcastController {
    private final PodcastService podcastService;

    @GetMapping
    public List<PodcastResponse> getAll() {
        return podcastService.getAll();
    }

    @GetMapping("/{id}")
    public PodcastResponse getById(@PathVariable Long id) {
        return podcastService.getById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public PodcastResponse create(@Valid @RequestBody PodcastRequest request) {
        return podcastService.create(request);
    }

    @PutMapping("/{id}")
    public PodcastResponse update(@PathVariable Long id, @Valid @RequestBody PodcastRequest request) {
        return podcastService.update(id, request);
    }

    @PostMapping("/{id}/episodes")
    @ResponseStatus(HttpStatus.CREATED)
    public PodcastResponse addEpisode(@PathVariable Long id, @Valid @RequestBody EpisodeRequest request) {
        return podcastService.addEpisode(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        podcastService.delete(id);
    }
}
