package com.task_mp.mediaportal.entity;

import jakarta.persistence.*;
import lombok.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "podcasts")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Podcast {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    @OneToMany(mappedBy = "podcast", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private List<PodcastEpisode> episodes = new ArrayList<>();
}
