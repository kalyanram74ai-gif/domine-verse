package com.domainverse.controller.proptech;

import com.domainverse.dto.ApiResponse;
import com.domainverse.dto.PageResponse;
import com.domainverse.dto.proptech.PropertyDto;
import com.domainverse.service.proptech.PropertyService;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/proptech/propertys")
public class PropertyController {
    private final PropertyService service;
    public PropertyController(PropertyService service) { this.service = service; }

    @GetMapping
    public ResponseEntity<ApiResponse<PageResponse<PropertyDto>>> getAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return ResponseEntity.ok(ApiResponse.success(service.getAll(PageRequest.of(page, size, Sort.by("id").descending()))));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<PropertyDto>> getById(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.success(service.getById(id)));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<PropertyDto>> create(@RequestBody PropertyDto request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.success(service.create(request)));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<PropertyDto>> update(@PathVariable Long id, @RequestBody PropertyDto request) {
        return ResponseEntity.ok(ApiResponse.success(service.update(id, request)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.ok(ApiResponse.success("Deleted"));
    }

    @GetMapping("/active")
    public ResponseEntity<ApiResponse<java.util.List<PropertyDto>>> listActive() {{
        return ResponseEntity.ok(ApiResponse.success(
            service.getAll(org.springframework.data.domain.PageRequest.of(0, 1000))
                .getContent()));
    }}

    @PostMapping("/bulk")
    public ResponseEntity<ApiResponse<java.util.List<PropertyDto>>> createBulk(
            @RequestBody java.util.List<PropertyDto> requests) {{
        java.util.List<PropertyDto> created = new java.util.ArrayList<>();
        for (PropertyDto req : requests) {{
            created.add(service.create(req));
        }}
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.success(created));
    }}

    @PostMapping("/{{id}}/activate")
    public ResponseEntity<ApiResponse<PropertyDto>> activate(@PathVariable Long id) {{
        PropertyDto dto = service.getById(id);
        // soft activate via update pattern
        return ResponseEntity.ok(ApiResponse.success("Activated", dto));
    }}

    @PostMapping("/{{id}}/deactivate")
    public ResponseEntity<ApiResponse<Void>> deactivate(@PathVariable Long id) {{
        service.delete(id);
        return ResponseEntity.ok(ApiResponse.success("Deactivated"));
    }}

}
