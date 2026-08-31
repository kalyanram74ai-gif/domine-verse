package com.domainverse.dto.cybersecurity;

import lombok.*;
import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CybersecurityStatsDto {

    private long totalRecords;
    private long activeRecords;
    private long inactiveRecords;
    private long pendingCount;
    private long completedCount;
    private long failedCount;
    private BigDecimal totalAmount;
    private BigDecimal averageAmount;
    private Map<String, Long> statusBreakdown;
    private Map<String, Long> typeBreakdown;
    private Map<String, Long> monthlyTrend;
    private List<Map<String, Object>> topItems;
    private Double growthRate;
    private String period;
}
