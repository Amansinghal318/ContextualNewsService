package com.example.contextual_news_service_1.controller;

import com.example.contextual_news_service_1.Dto.NewsResponse;
import com.example.contextual_news_service_1.service.TrendingService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class TrendingController {

    private final TrendingService
            trendingService;

    @GetMapping("/trending")
    public List<NewsResponse> trending(
            @RequestParam double lat,
            @RequestParam double lon,
            @RequestParam(defaultValue = "5")
            int limit) {

        return trendingService
                .getTrending(
                        lat,
                        lon,
                        limit);
    }
}
