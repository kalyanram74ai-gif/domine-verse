package com.domainverse.controller.facade;

import com.domainverse.dto.ApiResponse;
import com.domainverse.service.facade.HealthcareFacadeService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/healthcare/facade")
public class HealthcareFacadeController {

    private final HealthcareFacadeService facadeService;

    public HealthcareFacadeController(HealthcareFacadeService facadeService) {
        this.facadeService = facadeService;
    }

    @GetMapping("/dashboard")
    public ResponseEntity<ApiResponse<Map<String, Object>>> dashboard() {
        return ResponseEntity.ok(ApiResponse.success(facadeService.dashboard()));
    }

    @GetMapping("/health")
    public ResponseEntity<ApiResponse<Map<String, Object>>> health() {
        return ResponseEntity.ok(ApiResponse.success(facadeService.healthCheck()));
    }

    @GetMapping("/stats")
    public ResponseEntity<ApiResponse<Map<String, Long>>> stats() {
        return ResponseEntity.ok(ApiResponse.success(facadeService.quickStats()));
    }
}
