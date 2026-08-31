package com.domainverse.controller.analytics;

import com.domainverse.dto.ApiResponse;
import com.domainverse.dto.analytics.DashboardMetricsDto;
import com.domainverse.service.analytics.AnalyticsService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/analytics")
public class AnalyticsController {

    private final AnalyticsService analyticsService;

    public AnalyticsController(AnalyticsService analyticsService) {
        this.analyticsService = analyticsService;
    }

    @GetMapping("/platform")
    public ResponseEntity<ApiResponse<DashboardMetricsDto>> platformMetrics() {
        return ResponseEntity.ok(ApiResponse.success(analyticsService.getPlatformMetrics()));
    }

    @GetMapping("/domain/{code}")
    public ResponseEntity<ApiResponse<DashboardMetricsDto>> domainMetrics(@PathVariable String code) {
        return ResponseEntity.ok(ApiResponse.success(analyticsService.getDomainMetrics(code)));
    }
}
