package com.domainverse.service.impl.analytics;

import com.domainverse.dto.analytics.DashboardMetricsDto;
import com.domainverse.entity.User;
import com.domainverse.repository.*;
import com.domainverse.service.analytics.AnalyticsService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

@Service
public class AnalyticsServiceImpl implements AnalyticsService {

    private final UserRepository userRepository;
    private final DomainRepository domainRepository;

    public AnalyticsServiceImpl(UserRepository userRepository, DomainRepository domainRepository) {
        this.userRepository = userRepository;
        this.domainRepository = domainRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public DashboardMetricsDto getPlatformMetrics() {
        Map<String, Long> domainCounts = new HashMap<>();
        domainRepository.findByIsActiveTrueOrderByDisplayOrderAsc()
                .forEach(d -> domainCounts.put(d.getCode(), 0L));

        return DashboardMetricsDto.builder()
                .totalUsers(userRepository.count())
                .activeUsers(userRepository.countByIsActiveTrue())
                .totalDomains(domainRepository.count())
                .activeDomains(domainRepository.findByIsActiveTrueOrderByDisplayOrderAsc().size())
                .totalTransactions(0L)
                .totalRevenue(BigDecimal.ZERO)
                .totalExpenses(BigDecimal.ZERO)
                .pendingTransactions(0L)
                .failedTransactions(0L)
                .openIncidents(0L)
                .criticalThreats(0L)
                .onlineDevices(0L)
                .offlineDevices(0L)
                .activeShipments(0L)
                .totalPatients(0L)
                .todayAppointments(0L)
                .openCases(0L)
                .activePolicies(0L)
                .openClaims(0L)
                .totalProperties(0L)
                .domainRecordCounts(domainCounts)
                .build();
    }

    @Override
    @Transactional(readOnly = true)
    public DashboardMetricsDto getDomainMetrics(String domainCode) {
        DashboardMetricsDto metrics = getPlatformMetrics();
        // Domain-specific enrichment can be added per module
        return metrics;
    }

    @Transactional(readOnly = true)
    public long countActive() {
        return repository.countByIsActiveTrue();
    }

    @Transactional(readOnly = true)
    public java.util.List<AnalyticsDto> listActive() {
        return repository.findByIsActiveTrue().stream()
                .map(AnalyticsDto::fromEntity)
                .collect(java.util.stream.Collectors.toList());
    }

    @Transactional
    public AnalyticsDto activate(Long id) {
        Analytics entity = find(id);
        entity.setIsActive(true);
        return AnalyticsDto.fromEntity(repository.save(entity));
    }

    @Transactional
    public AnalyticsDto deactivate(Long id) {
        Analytics entity = find(id);
        entity.setIsActive(false);
        return AnalyticsDto.fromEntity(repository.save(entity));
    }

    @Transactional(readOnly = true)
    public boolean exists(Long id) {
        return repository.existsById(id);
    }

    @Transactional
    public java.util.List<AnalyticsDto> createBulk(java.util.List<AnalyticsDto> requests) {
        java.util.List<AnalyticsDto> results = new java.util.ArrayList<>();
        for (AnalyticsDto req : requests) {
            results.add(create(req));
        }
        return results;
    }

    @Transactional(readOnly = true)
    public org.springframework.data.domain.Page<AnalyticsDto> search(
            String keyword, org.springframework.data.domain.Pageable pageable) {
        // Default: return active page; domain-specific search can override
        return repository.findByIsActiveTrue(pageable).map(AnalyticsDto::fromEntity);
    }

    @Transactional
    public void softDeleteAll(java.util.List<Long> ids) {
        for (Long id : ids) {
            repository.findById(id).ifPresent(e -> {
                e.setIsActive(false);
                repository.save(e);
            });
        }
    }

}
