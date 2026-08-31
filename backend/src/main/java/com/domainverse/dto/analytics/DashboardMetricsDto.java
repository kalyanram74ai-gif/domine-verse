package com.domainverse.dto.analytics;

import lombok.*;
import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class DashboardMetricsDto {
    private long totalUsers;
    private long activeUsers;
    private long totalDomains;
    private long activeDomains;
    private long totalTransactions;
    private BigDecimal totalRevenue;
    private BigDecimal totalExpenses;
    private long pendingTransactions;
    private long failedTransactions;
    private long openIncidents;
    private long criticalThreats;
    private long onlineDevices;
    private long offlineDevices;
    private long activeShipments;
    private long totalPatients;
    private long todayAppointments;
    private long openCases;
    private long activePolicies;
    private long openClaims;
    private long totalProperties;
    private Map<String, Long> domainRecordCounts;
    private List<Map<String, Object>> recentActivity;
}
