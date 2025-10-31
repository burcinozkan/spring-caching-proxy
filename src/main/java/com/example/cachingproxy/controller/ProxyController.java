package com.example.cachingproxy.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.example.cachingproxy.service.CacheService;
import com.example.cachingproxy.service.ProxyService;
import jakarta.servlet.http.HttpServletRequest;

@RestController
public class ProxyController {
    private final CacheService cacheService;
    private final ProxyService proxyService;
    private final String origin = "https://dummyjson.com";
    private final long ttl = 60000; // cache süresi (ms) = 60 saniye

    public ProxyController(CacheService cacheService, ProxyService proxyService) {
        this.cacheService = cacheService;
        this.proxyService = proxyService;
    }

    @RequestMapping("/**")
    public ResponseEntity<String> proxy(HttpServletRequest request) {
        String path = request.getRequestURI();
        String fullUrl = origin + path;

        // Cache kontrolü
        if (cacheService.contains(fullUrl)) {
            System.out.println("CACHE'TEN GELDİ -> " + fullUrl);
            String cachedBody = cacheService.get(fullUrl);
            return ResponseEntity.ok()
                    .header("X-Cache", "HIT")
                    .body(cachedBody);
        }

        // Origin'den veriyi çek
        String body = proxyService.fetchFromOrigin(fullUrl);
        cacheService.put(fullUrl, body, ttl);

        System.out.println("ORIGIN'DEN ÇEKİLDİ -> " + fullUrl);

        return ResponseEntity.ok()
                .header("X-Cache", "MISS")
                .body(body);
    }
}
