package com.domainverse.controller.cybersecurity;

import com.domainverse.dto.ApiResponse;
import com.domainverse.dto.cybersecurity.CybersecurityStatsDto;
import com.domainverse.service.cybersecurity.CybersecurityReportService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/cybersecurity/reports")
public class CybersecurityReportController {

    private final CybersecurityReportService reportService;

    public CybersecurityReportController(CybersecurityReportService reportService) {
        this.reportService = reportService;
    }

    @GetMapping("/overview")
    public ResponseEntity<ApiResponse<CybersecurityStatsDto>> overview() {
        return ResponseEntity.ok(ApiResponse.success(reportService.getOverviewStats()));
    }

    @GetMapping("/period")
    public ResponseEntity<ApiResponse<CybersecurityStatsDto>> byPeriod(@RequestParam(defaultValue = "MONTH") String period) {
        return ResponseEntity.ok(ApiResponse.success(reportService.getStatsForPeriod(period)));
    }

    @GetMapping("/top")
    public ResponseEntity<ApiResponse<List<Map<String, Object>>>> top(@RequestParam(defaultValue = "10") int limit) {
        return ResponseEntity.ok(ApiResponse.success(reportService.getTopRecords(limit)));
    }

    @GetMapping("/status-distribution")
    public ResponseEntity<ApiResponse<Map<String, Long>>> statusDistribution() {
        return ResponseEntity.ok(ApiResponse.success(reportService.getStatusDistribution()));
    }

    @GetMapping("/monthly-trend")
    public ResponseEntity<ApiResponse<Map<String, Long>>> monthlyTrend(@RequestParam(defaultValue = "12") int months) {
        return ResponseEntity.ok(ApiResponse.success(reportService.getMonthlyTrend(months)));
    }

    @GetMapping("/export")
    public ResponseEntity<ApiResponse<List<Map<String, Object>>>> export() {
        return ResponseEntity.ok(ApiResponse.success(reportService.exportSummary()));
    }

    @GetMapping("/kpis")
    public ResponseEntity<ApiResponse<Map<String, Object>>> kpis() {
        return ResponseEntity.ok(ApiResponse.success(reportService.getKpis()));
    }

    @GetMapping("/detailed")
    public ResponseEntity<ApiResponse<java.util.Map<String, Object>>> detailed(
            @RequestParam(required = false) String from,
            @RequestParam(required = false) String to) {
        return ResponseEntity.ok(ApiResponse.success(reportService.getDetailedReport(from, to)));
    }

    @GetMapping("/comparison")
    public ResponseEntity<ApiResponse<java.util.List<java.util.Map<String, Object>>>> comparison(
            @RequestParam(defaultValue = "MONTH") String period1,
            @RequestParam(defaultValue = "YEAR") String period2) {
        return ResponseEntity.ok(ApiResponse.success(reportService.getComparison(period1, period2)));
    }

    @GetMapping(value = "/export/csv", produces = "text/csv")
    public ResponseEntity<byte[]> exportCsv() {
        byte[] data = reportService.exportCsv();
        return ResponseEntity.ok()
                .header("Content-Disposition", "attachment; filename=report.csv")
                .body(data);
    }

}
