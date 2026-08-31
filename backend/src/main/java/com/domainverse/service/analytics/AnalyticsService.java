package com.domainverse.service.analytics;

import com.domainverse.dto.analytics.DashboardMetricsDto;

public interface AnalyticsService {
    DashboardMetricsDto getPlatformMetrics();
    DashboardMetricsDto getDomainMetrics(String domainCode);
}
