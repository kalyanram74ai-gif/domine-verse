package com.domainverse.config;

import org.springframework.context.annotation.Configuration;

/**
 * Rate limiting configuration placeholder.
 * Integrate with Bucket4j or similar for production rate limits.
 */
@Configuration
public class RateLimitConfig {

    public static final int DEFAULT_REQUESTS_PER_MINUTE = 120;
    public static final int AUTH_REQUESTS_PER_MINUTE = 20;
    public static final int EXPORT_REQUESTS_PER_MINUTE = 10;

    public int getLimitForPath(String path) {
        if (path == null) return DEFAULT_REQUESTS_PER_MINUTE;
        if (path.startsWith("/api/auth")) return AUTH_REQUESTS_PER_MINUTE;
        if (path.contains("/export")) return EXPORT_REQUESTS_PER_MINUTE;
        return DEFAULT_REQUESTS_PER_MINUTE;
    }

    public boolean isRateLimitedPath(String path) {
        return path != null && path.startsWith("/api/");
    }
}
