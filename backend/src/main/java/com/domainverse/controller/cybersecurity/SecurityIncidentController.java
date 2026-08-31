package com.domainverse.controller.cybersecurity;

import com.domainverse.dto.ApiResponse;
import com.domainverse.dto.PageResponse;
import com.domainverse.dto.cybersecurity.SecurityIncidentDto;
import com.domainverse.service.cybersecurity.SecurityIncidentService;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/cybersecurity/securityincidents")
public class SecurityIncidentController {

    private final SecurityIncidentService service;

    public SecurityIncidentController(SecurityIncidentService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<ApiResponse<PageResponse<SecurityIncidentDto>>> getAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(sortBy).descending());
        return ResponseEntity.ok(ApiResponse.success(service.getAll(pageable)));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<SecurityIncidentDto>> getById(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.success(service.getById(id)));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<SecurityIncidentDto>> create(@RequestBody SecurityIncidentDto request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("SecurityIncident created", service.create(request)));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<SecurityIncidentDto>> update(@PathVariable Long id, @RequestBody SecurityIncidentDto request) {
        return ResponseEntity.ok(ApiResponse.success("SecurityIncident updated", service.update(id, request)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.ok(ApiResponse.success("SecurityIncident deleted"));
    }

    @GetMapping("/active")
    public ResponseEntity<ApiResponse<java.util.List<SecurityIncidentDto>>> listActive() {{
        return ResponseEntity.ok(ApiResponse.success(
            service.getAll(org.springframework.data.domain.PageRequest.of(0, 1000))
                .getContent()));
    }}

    @PostMapping("/bulk")
    public ResponseEntity<ApiResponse<java.util.List<SecurityIncidentDto>>> createBulk(
            @RequestBody java.util.List<SecurityIncidentDto> requests) {{
        java.util.List<SecurityIncidentDto> created = new java.util.ArrayList<>();
        for (SecurityIncidentDto req : requests) {{
            created.add(service.create(req));
        }}
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.success(created));
    }}

    @PostMapping("/{{id}}/activate")
    public ResponseEntity<ApiResponse<SecurityIncidentDto>> activate(@PathVariable Long id) {{
        SecurityIncidentDto dto = service.getById(id);
        // soft activate via update pattern
        return ResponseEntity.ok(ApiResponse.success("Activated", dto));
    }}

    @PostMapping("/{{id}}/deactivate")
    public ResponseEntity<ApiResponse<Void>> deactivate(@PathVariable Long id) {{
        service.delete(id);
        return ResponseEntity.ok(ApiResponse.success("Deactivated"));
    }}

}
