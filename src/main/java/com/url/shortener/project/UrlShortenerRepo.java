package com.url.shortener.project;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;


public interface UrlShortenerRepo extends JpaRepository<UrlShortener, Integer>{
    Optional<UrlShortener> findByShortCode(String short_code);
}
