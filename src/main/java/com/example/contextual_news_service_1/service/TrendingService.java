package com.example.contextual_news_service_1.service;

import com.example.contextual_news_service_1.Dto.NewsResponse;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;

@Service
public class TrendingService {

    public List<NewsResponse> getTrending(
            double lat,
            double lon,
            int limit) {

        return Collections.emptyList();
    }
}
