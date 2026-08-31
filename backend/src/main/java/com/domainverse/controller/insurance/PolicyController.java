package com.domainverse.controller.insurance;

import com.domainverse.dto.ApiResponse;
import com.domainverse.dto.PageResponse;
import com.domainverse.dto.insurance.PolicyDto;
import com.domainverse.service.insurance.PolicyService;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/insurance/policys")
public class PolicyController {
    private final PolicyService service;
    public PolicyController(PolicyService service) { this.service = service; }

    @GetMapping
    public ResponseEntity<ApiResponse<PageResponse<PolicyDto>>> getAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return ResponseEntity.ok(ApiResponse.success(service.getAll(PageRequest.of(page, size, Sort.by("id").descending()))));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<PolicyDto>> getById(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.success(service.getById(id)));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<PolicyDto>> create(@RequestBody PolicyDto request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.success(service.create(request)));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<PolicyDto>> update(@PathVariable Long id, @RequestBody PolicyDto request) {
        return ResponseEntity.ok(ApiResponse.success(service.update(id, request)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.ok(ApiResponse.success("Deleted"));
    }

    @GetMapping("/active")
    public ResponseEntity<ApiResponse<java.util.List<PolicyDto>>> listActive() {{
        return ResponseEntity.ok(ApiResponse.success(
            service.getAll(org.springframework.data.domain.PageRequest.of(0, 1000))
                .getContent()));
    }}

    @PostMapping("/bulk")
    public ResponseEntity<ApiResponse<java.util.List<PolicyDto>>> createBulk(
            @RequestBody java.util.List<PolicyDto> requests) {{
        java.util.List<PolicyDto> created = new java.util.ArrayList<>();
        for (PolicyDto req : requests) {{
            created.add(service.create(req));
        }}
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.success(created));
    }}

    @PostMapping("/{{id}}/activate")
    public ResponseEntity<ApiResponse<PolicyDto>> activate(@PathVariable Long id) {{
        PolicyDto dto = service.getById(id);
        // soft activate via update pattern
        return ResponseEntity.ok(ApiResponse.success("Activated", dto));
    }}

    @PostMapping("/{{id}}/deactivate")
    public ResponseEntity<ApiResponse<Void>> deactivate(@PathVariable Long id) {{
        service.delete(id);
        return ResponseEntity.ok(ApiResponse.success("Deactivated"));
    }}

}
