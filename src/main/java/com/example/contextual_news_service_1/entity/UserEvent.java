package com.example.contextual_news_service_1.entity;

import com.example.contextual_news_service_1.enums.EventType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
public class UserEvent {

    private String id;
    private String articleId;
    private String userId;
    private EventType eventType; // VIEW, CLICK
    private Double latitude;
    private Double longitude;
    private LocalDateTime eventTime;
}
