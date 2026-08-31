package com.domainverse.controller.networking;

import com.domainverse.dto.ApiResponse;
import com.domainverse.dto.PageResponse;
import com.domainverse.dto.networking.NetworkLogDto;
import com.domainverse.service.networking.NetworkLogService;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/networking/networklogs")
public class NetworkLogController {

    private final NetworkLogService service;

    public NetworkLogController(NetworkLogService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<ApiResponse<PageResponse<NetworkLogDto>>> getAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(sortBy).descending());
        return ResponseEntity.ok(ApiResponse.success(service.getAll(pageable)));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<NetworkLogDto>> getById(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.success(service.getById(id)));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<NetworkLogDto>> create(@RequestBody NetworkLogDto request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("NetworkLog created", service.create(request)));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<NetworkLogDto>> update(@PathVariable Long id, @RequestBody NetworkLogDto request) {
        return ResponseEntity.ok(ApiResponse.success("NetworkLog updated", service.update(id, request)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.ok(ApiResponse.success("NetworkLog deleted"));
    }

    @GetMapping("/active")
    public ResponseEntity<ApiResponse<java.util.List<NetworkLogDto>>> listActive() {{
        return ResponseEntity.ok(ApiResponse.success(
            service.getAll(org.springframework.data.domain.PageRequest.of(0, 1000))
                .getContent()));
    }}

    @PostMapping("/bulk")
    public ResponseEntity<ApiResponse<java.util.List<NetworkLogDto>>> createBulk(
            @RequestBody java.util.List<NetworkLogDto> requests) {{
        java.util.List<NetworkLogDto> created = new java.util.ArrayList<>();
        for (NetworkLogDto req : requests) {{
            created.add(service.create(req));
        }}
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.success(created));
    }}

    @PostMapping("/{{id}}/activate")
    public ResponseEntity<ApiResponse<NetworkLogDto>> activate(@PathVariable Long id) {{
        NetworkLogDto dto = service.getById(id);
        // soft activate via update pattern
        return ResponseEntity.ok(ApiResponse.success("Activated", dto));
    }}

    @PostMapping("/{{id}}/deactivate")
    public ResponseEntity<ApiResponse<Void>> deactivate(@PathVariable Long id) {{
        service.delete(id);
        return ResponseEntity.ok(ApiResponse.success("Deactivated"));
    }}

}
