package com.domainverse.config;

import org.springframework.cache.CacheManager;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.cache.concurrent.ConcurrentMapCacheManager;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@EnableCaching
public class CacheConfig {

    public static final String CACHE_DOMAINS = "domains";
    public static final String CACHE_ROLES = "roles";
    public static final String CACHE_STATS = "stats";
    public static final String CACHE_USERS = "users";

    @Bean
    public CacheManager cacheManager() {
        return new ConcurrentMapCacheManager(
                CACHE_DOMAINS, CACHE_ROLES, CACHE_STATS, CACHE_USERS
        );
    }
}
