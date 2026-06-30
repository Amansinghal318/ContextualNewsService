package com.example.contextual_news_service_1.controller;

import com.example.contextual_news_service_1.Dto.NewsRequest;
import com.example.contextual_news_service_1.Dto.NewsResponse;
import com.example.contextual_news_service_1.service.NewsService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/news")
@RequiredArgsConstructor
public class NewsController {

    private final NewsService service;

    @PostMapping
    public List<NewsResponse>
    search(
            @RequestBody
            NewsRequest request) {

        return service.search(request);
    }
}
