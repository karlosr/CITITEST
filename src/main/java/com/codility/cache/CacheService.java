package com.codility.cache;

import org.springframework.cache.CacheManager;
import org.springframework.cache.annotation.*;
import org.springframework.stereotype.Service;

@Service
public class CacheService {
    private final CacheManager cacheManager;

    public CacheService(CacheManager cacheManager) {
        this.cacheManager = cacheManager;
    }

    @CacheEvict(value = "#cacheName", allEntries = true)
    public void evict(String cacheName) {
        // La anotación @CacheEvict con allEntries=true limpia todo el cache especificado
    }

    @CacheEvict(value = {"users", "authors", "tasks"}, allEntries = true)
    public void evictAll() {
        // La anotación @CacheEvict limpia todos los caches especificados
    }
}
