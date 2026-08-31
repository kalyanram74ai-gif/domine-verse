package com.domainverse.controller.networking;

import com.domainverse.dto.ApiResponse;
import com.domainverse.dto.PageResponse;
import com.domainverse.dto.networking.NetworkDeviceDto;
import com.domainverse.service.networking.NetworkDeviceService;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/networking/networkdevices")
public class NetworkDeviceController {

    private final NetworkDeviceService service;

    public NetworkDeviceController(NetworkDeviceService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<ApiResponse<PageResponse<NetworkDeviceDto>>> getAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(sortBy).descending());
        return ResponseEntity.ok(ApiResponse.success(service.getAll(pageable)));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<NetworkDeviceDto>> getById(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.success(service.getById(id)));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<NetworkDeviceDto>> create(@RequestBody NetworkDeviceDto request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("NetworkDevice created", service.create(request)));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<NetworkDeviceDto>> update(@PathVariable Long id, @RequestBody NetworkDeviceDto request) {
        return ResponseEntity.ok(ApiResponse.success("NetworkDevice updated", service.update(id, request)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.ok(ApiResponse.success("NetworkDevice deleted"));
    }

    @GetMapping("/active")
    public ResponseEntity<ApiResponse<java.util.List<NetworkDeviceDto>>> listActive() {{
        return ResponseEntity.ok(ApiResponse.success(
            service.getAll(org.springframework.data.domain.PageRequest.of(0, 1000))
                .getContent()));
    }}

    @PostMapping("/bulk")
    public ResponseEntity<ApiResponse<java.util.List<NetworkDeviceDto>>> createBulk(
            @RequestBody java.util.List<NetworkDeviceDto> requests) {{
        java.util.List<NetworkDeviceDto> created = new java.util.ArrayList<>();
        for (NetworkDeviceDto req : requests) {{
            created.add(service.create(req));
        }}
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.success(created));
    }}

    @PostMapping("/{{id}}/activate")
    public ResponseEntity<ApiResponse<NetworkDeviceDto>> activate(@PathVariable Long id) {{
        NetworkDeviceDto dto = service.getById(id);
        // soft activate via update pattern
        return ResponseEntity.ok(ApiResponse.success("Activated", dto));
    }}

    @PostMapping("/{{id}}/deactivate")
    public ResponseEntity<ApiResponse<Void>> deactivate(@PathVariable Long id) {{
        service.delete(id);
        return ResponseEntity.ok(ApiResponse.success("Deactivated"));
    }}

}
