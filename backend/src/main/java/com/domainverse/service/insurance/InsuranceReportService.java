package com.domainverse.service.insurance;

import com.domainverse.dto.insurance.InsuranceStatsDto;
import java.util.List;
import java.util.Map;

public interface InsuranceReportService {
    InsuranceStatsDto getOverviewStats();
    InsuranceStatsDto getStatsForPeriod(String period);
    List<Map<String, Object>> getTopRecords(int limit);
    Map<String, Long> getStatusDistribution();
    Map<String, Long> getMonthlyTrend(int months);
    List<Map<String, Object>> exportSummary();
    Map<String, Object> getKpis();

    java.util.Map<String, Object> getDetailedReport(String from, String to);
    java.util.List<java.util.Map<String, Object>> getComparison(String period1, String period2);
    byte[] exportCsv();

}
