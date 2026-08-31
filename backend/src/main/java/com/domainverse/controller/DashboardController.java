package com.domainverse.controller;

import com.domainverse.dto.ApiResponse;
import com.domainverse.entity.User;
import com.domainverse.repository.DomainRepository;
import com.domainverse.repository.UserRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/dashboard")
public class DashboardController {

    private final UserRepository userRepository;
    private final DomainRepository domainRepository;

    public DashboardController(UserRepository userRepository, DomainRepository domainRepository) {
        this.userRepository = userRepository;
        this.domainRepository = domainRepository;
    }

    @GetMapping("/stats")
    public ResponseEntity<ApiResponse<Map<String, Object>>> getStats() {
        Map<String, Object> stats = new HashMap<>();
        stats.put("totalUsers", userRepository.count());
        stats.put("activeUsers", userRepository.countByIsActiveTrue());
        stats.put("activeStatusUsers", userRepository.countByStatus(User.UserStatus.ACTIVE));
        stats.put("totalDomains", domainRepository.count());
        stats.put("activeDomains", domainRepository.findByIsActiveTrueOrderByDisplayOrderAsc().size());
        return ResponseEntity.ok(ApiResponse.success(stats));
    }
}
