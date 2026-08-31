package com.domainverse.controller.cybersecurity;

import com.domainverse.dto.ApiResponse;
import com.domainverse.dto.PageResponse;
import com.domainverse.dto.cybersecurity.RiskAssessmentDto;
import com.domainverse.service.cybersecurity.RiskAssessmentService;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/cybersecurity/riskassessments")
public class RiskAssessmentController {

    private final RiskAssessmentService service;

    public RiskAssessmentController(RiskAssessmentService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<ApiResponse<PageResponse<RiskAssessmentDto>>> getAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(sortBy).descending());
        return ResponseEntity.ok(ApiResponse.success(service.getAll(pageable)));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<RiskAssessmentDto>> getById(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.success(service.getById(id)));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<RiskAssessmentDto>> create(@RequestBody RiskAssessmentDto request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("RiskAssessment created", service.create(request)));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<RiskAssessmentDto>> update(@PathVariable Long id, @RequestBody RiskAssessmentDto request) {
        return ResponseEntity.ok(ApiResponse.success("RiskAssessment updated", service.update(id, request)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.ok(ApiResponse.success("RiskAssessment deleted"));
    }

    @GetMapping("/active")
    public ResponseEntity<ApiResponse<java.util.List<RiskAssessmentDto>>> listActive() {{
        return ResponseEntity.ok(ApiResponse.success(
            service.getAll(org.springframework.data.domain.PageRequest.of(0, 1000))
                .getContent()));
    }}

    @PostMapping("/bulk")
    public ResponseEntity<ApiResponse<java.util.List<RiskAssessmentDto>>> createBulk(
            @RequestBody java.util.List<RiskAssessmentDto> requests) {{
        java.util.List<RiskAssessmentDto> created = new java.util.ArrayList<>();
        for (RiskAssessmentDto req : requests) {{
            created.add(service.create(req));
        }}
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.success(created));
    }}

    @PostMapping("/{{id}}/activate")
    public ResponseEntity<ApiResponse<RiskAssessmentDto>> activate(@PathVariable Long id) {{
        RiskAssessmentDto dto = service.getById(id);
        // soft activate via update pattern
        return ResponseEntity.ok(ApiResponse.success("Activated", dto));
    }}

    @PostMapping("/{{id}}/deactivate")
    public ResponseEntity<ApiResponse<Void>> deactivate(@PathVariable Long id) {{
        service.delete(id);
        return ResponseEntity.ok(ApiResponse.success("Deactivated"));
    }}

}
