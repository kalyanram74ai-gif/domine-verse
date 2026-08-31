package com.domainverse.service.healthcare;

import com.domainverse.dto.healthcare.HealthcareStatsDto;
import java.util.List;
import java.util.Map;

public interface HealthcareReportService {
    HealthcareStatsDto getOverviewStats();
    HealthcareStatsDto getStatsForPeriod(String period);
    List<Map<String, Object>> getTopRecords(int limit);
    Map<String, Long> getStatusDistribution();
    Map<String, Long> getMonthlyTrend(int months);
    List<Map<String, Object>> exportSummary();
    Map<String, Object> getKpis();

    java.util.Map<String, Object> getDetailedReport(String from, String to);
    java.util.List<java.util.Map<String, Object>> getComparison(String period1, String period2);
    byte[] exportCsv();

}
