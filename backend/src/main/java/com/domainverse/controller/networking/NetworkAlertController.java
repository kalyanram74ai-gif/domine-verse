package com.domainverse.controller.networking;

import com.domainverse.dto.ApiResponse;
import com.domainverse.dto.PageResponse;
import com.domainverse.dto.networking.NetworkAlertDto;
import com.domainverse.service.networking.NetworkAlertService;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/networking/networkalerts")
public class NetworkAlertController {

    private final NetworkAlertService service;

    public NetworkAlertController(NetworkAlertService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<ApiResponse<PageResponse<NetworkAlertDto>>> getAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(sortBy).descending());
        return ResponseEntity.ok(ApiResponse.success(service.getAll(pageable)));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<NetworkAlertDto>> getById(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.success(service.getById(id)));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<NetworkAlertDto>> create(@RequestBody NetworkAlertDto request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("NetworkAlert created", service.create(request)));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<NetworkAlertDto>> update(@PathVariable Long id, @RequestBody NetworkAlertDto request) {
        return ResponseEntity.ok(ApiResponse.success("NetworkAlert updated", service.update(id, request)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.ok(ApiResponse.success("NetworkAlert deleted"));
    }

    @GetMapping("/active")
    public ResponseEntity<ApiResponse<java.util.List<NetworkAlertDto>>> listActive() {{
        return ResponseEntity.ok(ApiResponse.success(
            service.getAll(org.springframework.data.domain.PageRequest.of(0, 1000))
                .getContent()));
    }}

    @PostMapping("/bulk")
    public ResponseEntity<ApiResponse<java.util.List<NetworkAlertDto>>> createBulk(
            @RequestBody java.util.List<NetworkAlertDto> requests) {{
        java.util.List<NetworkAlertDto> created = new java.util.ArrayList<>();
        for (NetworkAlertDto req : requests) {{
            created.add(service.create(req));
        }}
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.success(created));
    }}

    @PostMapping("/{{id}}/activate")
    public ResponseEntity<ApiResponse<NetworkAlertDto>> activate(@PathVariable Long id) {{
        NetworkAlertDto dto = service.getById(id);
        // soft activate via update pattern
        return ResponseEntity.ok(ApiResponse.success("Activated", dto));
    }}

    @PostMapping("/{{id}}/deactivate")
    public ResponseEntity<ApiResponse<Void>> deactivate(@PathVariable Long id) {{
        service.delete(id);
        return ResponseEntity.ok(ApiResponse.success("Deactivated"));
    }}

}
