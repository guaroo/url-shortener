package com.url.shortener.project;

import org.springframework.stereotype.Service;

import java.time.Instant;

import org.apache.commons.lang3.RandomStringUtils;

@Service
public class UrlShortenerService {
    private final UrlShortenerRepo urlShortenerRepo;

    public UrlShortenerService(UrlShortenerRepo urlShortenerRepo) {
        this.urlShortenerRepo = urlShortenerRepo;
    }

    public String links(String url) {
        String shortCode = RandomStringUtils.random(6, true, true);
        
        UrlShortener newUrl = new UrlShortener();
        newUrl.setClickCount(0);
        newUrl.setCreatedAt(Instant.now());
        newUrl.setOriginalUrl(url);
        newUrl.setShortCode(shortCode);
        urlShortenerRepo.save(newUrl);

        return shortCode;
    }    

    public String getOriginalUrl(String shortCode) {
        UrlShortener editedUrl = urlShortenerRepo.findByShortCode(shortCode).orElseThrow();

        editedUrl.setClickCount(editedUrl.getClickCount() + 1);
        urlShortenerRepo.save(editedUrl);

        return editedUrl.getOriginalUrl();
    }

    public DtoUrlData getStats(String shortCode) {
        UrlShortener urlData = urlShortenerRepo.findByShortCode(shortCode).orElseThrow();
        return new DtoUrlData(urlData.getClickCount(), urlData.getCreatedAt());
    }
}
