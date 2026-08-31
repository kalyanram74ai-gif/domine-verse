package com.domainverse.controller;

import com.domainverse.dto.ApiResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.sql.DataSource;
import java.sql.Connection;
import java.time.Instant;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/system")
public class SystemController {

    @Autowired(required = false)
    private DataSource dataSource;

    @Autowired
    private Environment environment;

    @GetMapping("/health")
    public ResponseEntity<ApiResponse<Map<String, Object>>> health() {
        Map<String, Object> health = new HashMap<>();
        health.put("status", "UP");
        health.put("timestamp", Instant.now().toString());
        health.put("application", environment.getProperty("spring.application.name", "DomainVerse"));
        boolean dbUp = false;
        try {
            if (dataSource != null) {
                try (Connection c = dataSource.getConnection()) {
                    dbUp = c.isValid(2);
                }
            }
        } catch (Exception e) {
            health.put("dbError", e.getMessage());
        }
        health.put("database", dbUp ? "UP" : "DOWN");
        return ResponseEntity.ok(ApiResponse.success(health));
    }

    @GetMapping("/info")
    public ResponseEntity<ApiResponse<Map<String, Object>>> info() {
        Map<String, Object> info = new HashMap<>();
        info.put("name", "DomainVerse");
        info.put("version", "1.0.0");
        info.put("description", "Multi-Domain Specialised Industry Management Platform");
        info.put("domains", List.of(
                "FINTECH", "HEALTHCARE", "CYBERSECURITY", "NETWORKING", "EMBEDDED",
                "LOGISTICS", "EDUCATION", "AGRICULTURE", "LEGAL", "INSURANCE", "PROPTECH"
        ));
        info.put("javaVersion", System.getProperty("java.version"));
        return ResponseEntity.ok(ApiResponse.success(info));
    }

    @GetMapping("/metrics/summary")
    public ResponseEntity<ApiResponse<Map<String, Object>>> metricsSummary() {
        Map<String, Object> m = new HashMap<>();
        Runtime rt = Runtime.getRuntime();
        m.put("heapUsedMB", (rt.totalMemory() - rt.freeMemory()) / (1024 * 1024));
        m.put("heapMaxMB", rt.maxMemory() / (1024 * 1024));
        m.put("processors", rt.availableProcessors());
        return ResponseEntity.ok(ApiResponse.success(m));
    }
}
