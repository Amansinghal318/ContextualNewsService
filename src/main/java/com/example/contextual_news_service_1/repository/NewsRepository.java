package com.example.contextual_news_service_1.repository;

import com.example.contextual_news_service_1.entity.NewsArticle;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface NewsRepository
        extends JpaRepository<NewsArticle, String> {

    List<NewsArticle>
    findBySourceNameIgnoreCase(String source);

    List<NewsArticle>
    findByCategoryContainingIgnoreCase(String category);

    List<NewsArticle>
    findByRelevanceScoreGreaterThan(Double score);

    @Query("""
           SELECT n
           FROM NewsArticle n
           WHERE lower(n.title)
           LIKE lower(concat('%',:text,'%'))
           OR lower(n.description)
           LIKE lower(concat('%',:text,'%'))
           """)
    List<NewsArticle> search(String text);
}
