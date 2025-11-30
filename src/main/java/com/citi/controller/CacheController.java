package com.citi.controller;

import com.codility.cache.CacheService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/cache")
public class CacheController {

    @Autowired
    private CacheService cacheService;

    @DeleteMapping("/{cacheName}")
    public ResponseEntity<String> evictCache(@PathVariable String cacheName) {
        try {
            cacheService.evict(cacheName);
            return ResponseEntity.ok("Cache '" + cacheName + "' limpiado exitosamente");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error al limpiar cache: " + e.getMessage());
        }
    }
    
    @DeleteMapping("/all")
    public ResponseEntity<String> evictAllCaches() {
        try {
            cacheService.evictAll();
            return ResponseEntity.ok("Todos los caches limpiados exitosamente");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error al limpiar todos los caches: " + e.getMessage());
        }
    }
}