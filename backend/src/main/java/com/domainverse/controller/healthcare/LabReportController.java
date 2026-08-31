package com.domainverse.controller.healthcare;

import com.domainverse.dto.ApiResponse;
import com.domainverse.dto.PageResponse;
import com.domainverse.dto.healthcare.LabReportDto;
import com.domainverse.service.healthcare.LabReportService;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/healthcare/labreports")
public class LabReportController {

    private final LabReportService service;

    public LabReportController(LabReportService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<ApiResponse<PageResponse<LabReportDto>>> getAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(sortBy).descending());
        return ResponseEntity.ok(ApiResponse.success(service.getAll(pageable)));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<LabReportDto>> getById(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.success(service.getById(id)));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<LabReportDto>> create(@RequestBody LabReportDto request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("LabReport created", service.create(request)));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<LabReportDto>> update(@PathVariable Long id, @RequestBody LabReportDto request) {
        return ResponseEntity.ok(ApiResponse.success("LabReport updated", service.update(id, request)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.ok(ApiResponse.success("LabReport deleted"));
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
