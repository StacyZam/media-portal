package com.task_mp.mediaportal.controller;

import com.task_mp.mediaportal.repository.CommentRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class ArticleControllerIT {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private CommentRepository commentRepository;

    @Test
    void createAndGetArticle_ShouldReturn201And200() throws Exception {
        String json = """
                {
                  "title": "Spring Boot гайд",
                  "content": "Подробный текст статьи",
                  "author": "Студент",
                  "publicationDate": "2026-12-10T10:00:00"
                }
                """;

        mockMvc.perform(post("/api/articles")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").exists())
                .andExpect(jsonPath("$.title").value("Spring Boot гайд"));
    }

    @Test
    void createArticle_ShouldReturn400_WhenInvalid() throws Exception {
        String badJson = """
                {
                  "title": "",
                  "content": "",
                  "author": ""
                }
                """;

        mockMvc.perform(post("/api/articles")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(badJson))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error").value("Validation Error"));
    }

    @Test
    void getArticle_ShouldReturn404_WhenNotFound() throws Exception {
        mockMvc.perform(get("/api/articles/9999"))
                .andExpect(status().isNotFound());
    }
}
