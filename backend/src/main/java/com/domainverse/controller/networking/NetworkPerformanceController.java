package com.domainverse.controller.networking;

import com.domainverse.dto.ApiResponse;
import com.domainverse.dto.PageResponse;
import com.domainverse.dto.networking.NetworkPerformanceDto;
import com.domainverse.service.networking.NetworkPerformanceService;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/networking/networkperformances")
public class NetworkPerformanceController {

    private final NetworkPerformanceService service;

    public NetworkPerformanceController(NetworkPerformanceService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<ApiResponse<PageResponse<NetworkPerformanceDto>>> getAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(sortBy).descending());
        return ResponseEntity.ok(ApiResponse.success(service.getAll(pageable)));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<NetworkPerformanceDto>> getById(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.success(service.getById(id)));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<NetworkPerformanceDto>> create(@RequestBody NetworkPerformanceDto request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("NetworkPerformance created", service.create(request)));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<NetworkPerformanceDto>> update(@PathVariable Long id, @RequestBody NetworkPerformanceDto request) {
        return ResponseEntity.ok(ApiResponse.success("NetworkPerformance updated", service.update(id, request)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.ok(ApiResponse.success("NetworkPerformance deleted"));
    }

    @GetMapping("/active")
    public ResponseEntity<ApiResponse<java.util.List<NetworkPerformanceDto>>> listActive() {{
        return ResponseEntity.ok(ApiResponse.success(
            service.getAll(org.springframework.data.domain.PageRequest.of(0, 1000))
                .getContent()));
    }}

    @PostMapping("/bulk")
    public ResponseEntity<ApiResponse<java.util.List<NetworkPerformanceDto>>> createBulk(
            @RequestBody java.util.List<NetworkPerformanceDto> requests) {{
        java.util.List<NetworkPerformanceDto> created = new java.util.ArrayList<>();
        for (NetworkPerformanceDto req : requests) {{
            created.add(service.create(req));
        }}
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.success(created));
    }}

    @PostMapping("/{{id}}/activate")
    public ResponseEntity<ApiResponse<NetworkPerformanceDto>> activate(@PathVariable Long id) {{
        NetworkPerformanceDto dto = service.getById(id);
        // soft activate via update pattern
        return ResponseEntity.ok(ApiResponse.success("Activated", dto));
    }}

    @PostMapping("/{{id}}/deactivate")
    public ResponseEntity<ApiResponse<Void>> deactivate(@PathVariable Long id) {{
        service.delete(id);
        return ResponseEntity.ok(ApiResponse.success("Deactivated"));
    }}

}
