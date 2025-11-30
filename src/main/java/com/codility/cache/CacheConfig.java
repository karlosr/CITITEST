package com.codility.cache;

import org.springframework.cache.CacheManager;
import org.springframework.cache.annotation.*;
import org.springframework.cache.concurrent.ConcurrentMapCacheManager;
import org.springframework.cache.interceptor.KeyGenerator;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@EnableCaching
public class CacheConfig {
    
    @Bean
    public CacheManager cacheManager() {
        return new ConcurrentMapCacheManager("users", "authors", "tasks");
    }
    
    @Bean("authorKeyGenerator")
    public KeyGenerator authorKeyGenerator() {
        return (target, method, params) -> {
            if (method.getName().equals("findBy") && params.length > 0) {
                return "AuthorService.findBy:" + params[0].toString();
            }
            return target.getClass().getSimpleName() + "_" + method.getName() + "_" + java.util.Arrays.toString(params);
        };
    }
}