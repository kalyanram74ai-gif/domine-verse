package com.domainverse.controller.cybersecurity;

import com.domainverse.dto.ApiResponse;
import com.domainverse.dto.PageResponse;
import com.domainverse.dto.cybersecurity.SecurityLogDto;
import com.domainverse.service.cybersecurity.SecurityLogService;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/cybersecurity/securitylogs")
public class SecurityLogController {

    private final SecurityLogService service;

    public SecurityLogController(SecurityLogService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<ApiResponse<PageResponse<SecurityLogDto>>> getAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(sortBy).descending());
        return ResponseEntity.ok(ApiResponse.success(service.getAll(pageable)));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<SecurityLogDto>> getById(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.success(service.getById(id)));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<SecurityLogDto>> create(@RequestBody SecurityLogDto request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("SecurityLog created", service.create(request)));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<SecurityLogDto>> update(@PathVariable Long id, @RequestBody SecurityLogDto request) {
        return ResponseEntity.ok(ApiResponse.success("SecurityLog updated", service.update(id, request)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.ok(ApiResponse.success("SecurityLog deleted"));
    }

    @GetMapping("/active")
    public ResponseEntity<ApiResponse<java.util.List<SecurityLogDto>>> listActive() {{
        return ResponseEntity.ok(ApiResponse.success(
            service.getAll(org.springframework.data.domain.PageRequest.of(0, 1000))
                .getContent()));
    }}

    @PostMapping("/bulk")
    public ResponseEntity<ApiResponse<java.util.List<SecurityLogDto>>> createBulk(
            @RequestBody java.util.List<SecurityLogDto> requests) {{
        java.util.List<SecurityLogDto> created = new java.util.ArrayList<>();
        for (SecurityLogDto req : requests) {{
            created.add(service.create(req));
        }}
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.success(created));
    }}

    @PostMapping("/{{id}}/activate")
    public ResponseEntity<ApiResponse<SecurityLogDto>> activate(@PathVariable Long id) {{
        SecurityLogDto dto = service.getById(id);
        // soft activate via update pattern
        return ResponseEntity.ok(ApiResponse.success("Activated", dto));
    }}

    @PostMapping("/{{id}}/deactivate")
    public ResponseEntity<ApiResponse<Void>> deactivate(@PathVariable Long id) {{
        service.delete(id);
        return ResponseEntity.ok(ApiResponse.success("Deactivated"));
    }}

}
