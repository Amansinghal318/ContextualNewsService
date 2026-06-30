package com.example.contextual_news_service_1.utils;

import com.example.contextual_news_service_1.entity.NewsArticle;
import com.example.contextual_news_service_1.repository.NewsRepository;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.io.InputStream;
import java.util.List;

@Component
@RequiredArgsConstructor
public class DataLoader implements CommandLineRunner {

    private final NewsRepository repository;

    @Override
    public void run(String... args) throws Exception {

        if (repository.count() > 0)
            return;
        ObjectMapper mapper = new ObjectMapper();
        mapper.registerModule(new JavaTimeModule());
        mapper.disable( SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);

        InputStream is =
                getClass().getResourceAsStream("/news_data.json");

        List<NewsArticle> articles =
                mapper.readValue(
                        is,
                        new TypeReference<List<NewsArticle>>() {});

        repository.saveAll(articles);
    }
}
