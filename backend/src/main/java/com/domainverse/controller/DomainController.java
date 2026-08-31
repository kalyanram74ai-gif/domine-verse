package com.domainverse.controller;

import com.domainverse.dto.ApiResponse;
import com.domainverse.dto.DomainDto;
import com.domainverse.service.DomainService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/domains")
public class DomainController {

    private final DomainService domainService;

    public DomainController(DomainService domainService) {
        this.domainService = domainService;
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<DomainDto>>> getAllDomains() {
        return ResponseEntity.ok(ApiResponse.success(domainService.getAllDomains()));
    }

    @GetMapping("/active")
    public ResponseEntity<ApiResponse<List<DomainDto>>> getActiveDomains() {
        return ResponseEntity.ok(ApiResponse.success(domainService.getActiveDomains()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<DomainDto>> getDomainById(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.success(domainService.getDomainById(id)));
    }

    @GetMapping("/code/{code}")
    public ResponseEntity<ApiResponse<DomainDto>> getDomainByCode(@PathVariable String code) {
        return ResponseEntity.ok(ApiResponse.success(domainService.getDomainByCode(code)));
    }
}
