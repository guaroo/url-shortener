package com.url.shortener.project;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.net.URI;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;



@RestController
@RequestMapping("/urls")
public class UrlShortenerController {
    private final UrlShortenerService urlShortenerService;

    public UrlShortenerController(UrlShortenerService urlShortenerService) {
        this.urlShortenerService = urlShortenerService;
    }

    @PostMapping("/links")
    public ResponseEntity<String> links(@RequestParam("url") String url) {
        String newShortCode = urlShortenerService.links(url);
        return new ResponseEntity<>(newShortCode, HttpStatus.OK);
    }
    
    @GetMapping("/{shortCode}")
    public ResponseEntity<Void> getOriginalUrl(@PathVariable("shortCode") String shortCode) {
        String originalUrl = urlShortenerService.getOriginalUrl(shortCode);
        return ResponseEntity.status(HttpStatus.FOUND).location(URI.create(originalUrl)).build();
    }
    
    @GetMapping("/links/{shortCode}/stats")
    public ResponseEntity<DtoUrlData> getMethodName(@PathVariable("shortCode") String shortCode) {
        return new ResponseEntity<DtoUrlData>(urlShortenerService.getStats(shortCode), HttpStatus.OK);
    }
    
}
