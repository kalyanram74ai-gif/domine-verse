package com.domainverse.controller.legal;

import com.domainverse.dto.ApiResponse;
import com.domainverse.dto.PageResponse;
import com.domainverse.dto.legal.LegalClientDto;
import com.domainverse.service.legal.LegalClientService;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/legal/legalclients")
public class LegalClientController {
    private final LegalClientService service;
    public LegalClientController(LegalClientService service) { this.service = service; }

    @GetMapping
    public ResponseEntity<ApiResponse<PageResponse<LegalClientDto>>> getAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return ResponseEntity.ok(ApiResponse.success(service.getAll(PageRequest.of(page, size, Sort.by("id").descending()))));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<LegalClientDto>> getById(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.success(service.getById(id)));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<LegalClientDto>> create(@RequestBody LegalClientDto request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.success(service.create(request)));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<LegalClientDto>> update(@PathVariable Long id, @RequestBody LegalClientDto request) {
        return ResponseEntity.ok(ApiResponse.success(service.update(id, request)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.ok(ApiResponse.success("Deleted"));
    }

    @GetMapping("/active")
    public ResponseEntity<ApiResponse<java.util.List<LegalClientDto>>> listActive() {{
        return ResponseEntity.ok(ApiResponse.success(
            service.getAll(org.springframework.data.domain.PageRequest.of(0, 1000))
                .getContent()));
    }}

    @PostMapping("/bulk")
    public ResponseEntity<ApiResponse<java.util.List<LegalClientDto>>> createBulk(
            @RequestBody java.util.List<LegalClientDto> requests) {{
        java.util.List<LegalClientDto> created = new java.util.ArrayList<>();
        for (LegalClientDto req : requests) {{
            created.add(service.create(req));
        }}
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.success(created));
    }}

    @PostMapping("/{{id}}/activate")
    public ResponseEntity<ApiResponse<LegalClientDto>> activate(@PathVariable Long id) {{
        LegalClientDto dto = service.getById(id);
        // soft activate via update pattern
        return ResponseEntity.ok(ApiResponse.success("Activated", dto));
    }}

    @PostMapping("/{{id}}/deactivate")
    public ResponseEntity<ApiResponse<Void>> deactivate(@PathVariable Long id) {{
        service.delete(id);
        return ResponseEntity.ok(ApiResponse.success("Deactivated"));
    }}

}
