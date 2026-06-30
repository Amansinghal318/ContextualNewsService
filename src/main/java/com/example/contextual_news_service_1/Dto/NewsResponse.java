package com.example.contextual_news_service_1.Dto;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
public class NewsResponse {

    private String id;
    private String title;
    private String description;
    private String url;
    private LocalDateTime publicationDate;
    private String sourceName;
    private List<String> category;
    private Double relevanceScore;
    private String summary;
}