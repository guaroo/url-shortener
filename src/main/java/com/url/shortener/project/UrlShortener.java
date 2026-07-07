package com.url.shortener.project;

import java.time.Instant;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Data
@Table(
    name = "UrlShortener",
    indexes = {
        @Index(name = "idx_short_code", columnList = "short_code")
    }
)
public class UrlShortener {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(unique = true, name = "short_code")
    private String shortCode;
    @Column(name = "original_url")
    private String originalUrl;
    @Column(name = "click_count")
    private Integer clickCount;
    @Column(name = "created_at")
    public Instant createdAt;
}
