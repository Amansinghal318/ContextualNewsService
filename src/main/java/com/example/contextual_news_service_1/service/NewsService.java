package com.example.contextual_news_service_1.service;

import com.example.contextual_news_service_1.Dto.LLMResponse;
import com.example.contextual_news_service_1.Dto.NewsRequest;
import com.example.contextual_news_service_1.Dto.NewsResponse;
import com.example.contextual_news_service_1.entity.NewsArticle;
import com.example.contextual_news_service_1.repository.NewsRepository;
import com.example.contextual_news_service_1.utils.HaversineUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class NewsService {

    private final NewsRepository repository;
    private final LLMService llmService;

    public List<NewsResponse> search(
            NewsRequest request) {

        LLMResponse llm =
                llmService.analyze(
                        request.getQuery());

        List<NewsArticle> articles;

        switch (llm.getIntent()) {

            case "score":
                articles =
                        repository
                                .findByRelevanceScoreGreaterThan(0.7);
                break;

//            case "source":
//                articles =
//                        repository
//                                .findBySourceNameIgnoreCase("News18");
//                break;

            case "nearby":
                articles =
                        nearby(
                                request.getLatitude(),
                                request.getLongitude(),
                                10);
                break;

            default:
                articles =
                        repository
                                .search(
                                        request.getQuery());
        }

        return articles.stream()
                .limit(5)
                .map(this::toResponse)
                .toList();
    }

    private List<NewsArticle> nearby(
            Double lat,
            Double lon,
            double radiusKm) {

        return repository.findAll()
                .stream()
                .filter(a ->
                        HaversineUtil.distance(
                                lat,
                                lon,
                                a.getLatitude(),
                                a.getLongitude())
                                <= radiusKm)
                .toList();
    }

    private NewsResponse toResponse(
            NewsArticle article) {

        return NewsResponse.builder()
                .title(article.getTitle())
                .description(article.getDescription())
                .url(article.getUrl())
                .publicationDate(
                        article.getPublicationDate())
                .sourceName(article.getSourceName())
                .category(article.getCategory())
                .relevanceScore(
                        article.getRelevanceScore())
                .summary(
                        article.getDescription())
                .build();
    }
}
