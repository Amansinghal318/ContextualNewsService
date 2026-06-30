package com.example.contextual_news_service_1.service;

import com.example.contextual_news_service_1.Dto.LLMResponse;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LLMService {

    public LLMResponse analyze(String query) {

        query = query.toLowerCase();

        if (query.contains("near")) {
            return LLMResponse.builder()
                    .intent("nearby")
                    .build();
        }

        if (query.contains("source")) {
            return LLMResponse.builder()
                    .intent("source")
                    .build();
        }

        if (query.contains("technology")) {
            return LLMResponse.builder()
                    .intent("category")
                    .entities(List.of("technology"))
                    .build();
        }

        return LLMResponse.builder()
                .intent("search")
                .keywords(List.of(query))
                .build();
    }
}
