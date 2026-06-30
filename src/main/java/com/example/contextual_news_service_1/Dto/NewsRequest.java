package com.example.contextual_news_service_1.Dto;

import lombok.Data;

@Data
public class NewsRequest {

    private String query;
    private Double latitude;
    private Double longitude;
}
