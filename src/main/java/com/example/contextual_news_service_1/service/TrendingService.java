package com.example.contextual_news_service_1.service;

import com.example.contextual_news_service_1.Dto.NewsResponse;
import com.example.contextual_news_service_1.entity.NewsArticle;
import com.example.contextual_news_service_1.repository.NewsRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;


@Service
@RequiredArgsConstructor
public class TrendingService {

    private final NewsRepository newsRepository;

    @Cacheable(
            value = "trending-news",
            key = "T(java.lang.Math).round(#lat*10) + '_' + T(java.lang.Math).round(#lon*10) + '_' + #limit"
    )
    public List<NewsResponse> getTrending(
            Double lat,
            Double lon,
            Integer limit) {

        return calculateTrending(lat, lon, limit);
    }

    private List<NewsResponse> calculateTrending(
            Double lat,
            Double lon,
            Integer limit) {

        List<NewsArticle> articles = newsRepository.findAll();

        return articles.stream()
                .sorted(
                        Comparator.comparingDouble(
                                article -> calculateDistance(
                                        lat,
                                        lon,
                                        article.getLatitude(),
                                        article.getLongitude()
                                )
                        )
                )
                .limit(limit)
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    private NewsResponse toResponse(NewsArticle article) {
        return NewsResponse.builder()
                .id(article.getId())
                .title(article.getTitle())
                .description(article.getDescription())
                .url(article.getUrl())
                .sourceName(article.getSourceName())
                .publicationDate(article.getPublicationDate())
                .category(article.getCategory())
                .relevanceScore(article.getRelevanceScore())
                .build();
    }

    @CacheEvict(
            value = "trending-news",
            allEntries = true
    )
    @Scheduled(fixedRate = 300000)
    public void clearTrendingCache() {
        System.out.println("Trending cache cleared");
    }

    private double calculateDistance(
            Double lat1,
            Double lon1,
            Double lat2,
            Double lon2) {

        final int EARTH_RADIUS = 6371;

        double latDistance = Math.toRadians(lat2 - lat1);
        double lonDistance = Math.toRadians(lon2 - lon1);

        double a =
                Math.sin(latDistance / 2) * Math.sin(latDistance / 2)
                        + Math.cos(Math.toRadians(lat1))
                        * Math.cos(Math.toRadians(lat2))
                        * Math.sin(lonDistance / 2)
                        * Math.sin(lonDistance / 2);

        double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));

        return EARTH_RADIUS * c;
    }
}