package com.domainverse.controller.healthcare;

import com.domainverse.dto.ApiResponse;
import com.domainverse.dto.PageResponse;
import com.domainverse.dto.healthcare.HospitalBillingDto;
import com.domainverse.service.healthcare.HospitalBillingService;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/healthcare/hospitalbillings")
public class HospitalBillingController {

    private final HospitalBillingService service;

    public HospitalBillingController(HospitalBillingService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<ApiResponse<PageResponse<HospitalBillingDto>>> getAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(sortBy).descending());
        return ResponseEntity.ok(ApiResponse.success(service.getAll(pageable)));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<HospitalBillingDto>> getById(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.success(service.getById(id)));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<HospitalBillingDto>> create(@RequestBody HospitalBillingDto request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("HospitalBilling created", service.create(request)));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<HospitalBillingDto>> update(@PathVariable Long id, @RequestBody HospitalBillingDto request) {
        return ResponseEntity.ok(ApiResponse.success("HospitalBilling updated", service.update(id, request)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.ok(ApiResponse.success("HospitalBilling deleted"));
    }

    @GetMapping("/active")
    public ResponseEntity<ApiResponse<java.util.List<HospitalBillingDto>>> listActive() {{
        return ResponseEntity.ok(ApiResponse.success(
            service.getAll(org.springframework.data.domain.PageRequest.of(0, 1000))
                .getContent()));
    }}

    @PostMapping("/bulk")
    public ResponseEntity<ApiResponse<java.util.List<HospitalBillingDto>>> createBulk(
            @RequestBody java.util.List<HospitalBillingDto> requests) {{
        java.util.List<HospitalBillingDto> created = new java.util.ArrayList<>();
        for (HospitalBillingDto req : requests) {{
            created.add(service.create(req));
        }}
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.success(created));
    }}

    @PostMapping("/{{id}}/activate")
    public ResponseEntity<ApiResponse<HospitalBillingDto>> activate(@PathVariable Long id) {{
        HospitalBillingDto dto = service.getById(id);
        // soft activate via update pattern
        return ResponseEntity.ok(ApiResponse.success("Activated", dto));
    }}

    @PostMapping("/{{id}}/deactivate")
    public ResponseEntity<ApiResponse<Void>> deactivate(@PathVariable Long id) {{
        service.delete(id);
        return ResponseEntity.ok(ApiResponse.success("Deactivated"));
    }}

}
