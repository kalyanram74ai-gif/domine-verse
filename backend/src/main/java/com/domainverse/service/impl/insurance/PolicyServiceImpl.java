package com.domainverse.service.impl.insurance;

import com.domainverse.dto.PageResponse;
import com.domainverse.dto.insurance.PolicyDto;
import com.domainverse.entity.insurance.Policy;
import com.domainverse.exception.ResourceNotFoundException;
import com.domainverse.repository.insurance.PolicyRepository;
import com.domainverse.service.insurance.PolicyService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class PolicyServiceImpl implements PolicyService {

    private final PolicyRepository repository;

    public PolicyServiceImpl(PolicyRepository repository) { this.repository = repository; }

    @Override @Transactional(readOnly = true)
    public PageResponse<PolicyDto> getAll(Pageable pageable) {
        return PageResponse.from(repository.findByIsActiveTrue(pageable).map(PolicyDto::fromEntity));
    }

    @Override @Transactional(readOnly = true)
    public PolicyDto getById(Long id) { return PolicyDto.fromEntity(find(id)); }

    @Override @Transactional
    public PolicyDto create(PolicyDto request) {
        Policy e = Policy.builder().build(); map(request, e); e.setIsActive(true);
        return PolicyDto.fromEntity(repository.save(e));
    }

    @Override @Transactional
    public PolicyDto update(Long id, PolicyDto request) {
        Policy e = find(id); map(request, e); return PolicyDto.fromEntity(repository.save(e));
    }

    @Override @Transactional
    public void delete(Long id) { Policy e = find(id); e.setIsActive(false); repository.save(e); }

    private Policy find(Long id) {
        return repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Policy", "id", id));
    }

    private void map(PolicyDto dto, Policy entity) {
        if (dto.getPolicyNumber() != null) entity.setPolicyNumber(dto.getPolicyNumber());
        if (dto.getCustomerId() != null) entity.setCustomerId(dto.getCustomerId());
        if (dto.getPolicyType() != null) entity.setPolicyType(dto.getPolicyType());
        if (dto.getPremiumAmount() != null) entity.setPremiumAmount(dto.getPremiumAmount());
        if (dto.getCoverageAmount() != null) entity.setCoverageAmount(dto.getCoverageAmount());
        if (dto.getStartDate() != null) entity.setStartDate(dto.getStartDate());
        if (dto.getEndDate() != null) entity.setEndDate(dto.getEndDate());
        if (dto.getStatus() != null) { try { entity.setStatus(Policy.PolicyStatus.valueOf(dto.getStatus())); } catch (Exception ignored) {} }
        if (dto.getPaymentFrequency() != null) entity.setPaymentFrequency(dto.getPaymentFrequency());
    }

    @Transactional(readOnly = true)
    public long countActive() {
        return repository.countByIsActiveTrue();
    }

    @Transactional(readOnly = true)
    public java.util.List<PolicyDto> listActive() {
        return repository.findByIsActiveTrue().stream()
                .map(PolicyDto::fromEntity)
                .collect(java.util.stream.Collectors.toList());
    }

    @Transactional
    public PolicyDto activate(Long id) {
        Policy entity = find(id);
        entity.setIsActive(true);
        return PolicyDto.fromEntity(repository.save(entity));
    }

    @Transactional
    public PolicyDto deactivate(Long id) {
        Policy entity = find(id);
        entity.setIsActive(false);
        return PolicyDto.fromEntity(repository.save(entity));
    }

    @Transactional(readOnly = true)
    public boolean exists(Long id) {
        return repository.existsById(id);
    }

    @Transactional
    public java.util.List<PolicyDto> createBulk(java.util.List<PolicyDto> requests) {
        java.util.List<PolicyDto> results = new java.util.ArrayList<>();
        for (PolicyDto req : requests) {
            results.add(create(req));
        }
        return results;
    }

    @Transactional(readOnly = true)
    public org.springframework.data.domain.Page<PolicyDto> search(
            String keyword, org.springframework.data.domain.Pageable pageable) {
        // Default: return active page; domain-specific search can override
        return repository.findByIsActiveTrue(pageable).map(PolicyDto::fromEntity);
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


    @Transactional(readOnly = true)
    public java.util.Map<String, Object> getSummary() {
        java.util.Map<String, Object> summary = new java.util.LinkedHashMap<>();
        summary.put("total", repository.count());
        summary.put("active", repository.countByIsActiveTrue());
        summary.put("inactive", repository.count() - repository.countByIsActiveTrue());
        return summary;
    }

    @Transactional(readOnly = true)
    public java.util.List<PolicyDto> findRecent(int limit) {
        org.springframework.data.domain.Pageable pageable =
                org.springframework.data.domain.PageRequest.of(0, Math.max(1, Math.min(limit, 100)),
                        org.springframework.data.domain.Sort.by("id").descending());
        return repository.findByIsActiveTrue(pageable).map(PolicyDto::fromEntity).getContent();
    }

    @Transactional(readOnly = true)
    public java.util.Optional<PolicyDto> findFirstActive() {
        return repository.findByIsActiveTrue().stream().findFirst().map(PolicyDto::fromEntity);
    }

    @Transactional
    public int deactivateOlderThan(java.time.LocalDateTime cutoff) {
        int count = 0;
        for (Policy entity : repository.findAll()) {
            if (entity.getCreatedAt() != null && entity.getCreatedAt().isBefore(cutoff)
                    && Boolean.TRUE.equals(entity.getIsActive())) {
                entity.setIsActive(false);
                repository.save(entity);
                count++;
            }
        }
        return count;
    }

    @Transactional(readOnly = true)
    public boolean anyActive() {
        return repository.countByIsActiveTrue() > 0;
    }

    @Transactional
    public PolicyDto duplicate(Long id) {
        Policy source = find(id);
        Policy copy = Policy.builder().build();
        copy.setIsActive(true);
        // Copy is domain-specific; service create path used for base fields
        return PolicyDto.fromEntity(repository.save(copy));
    }

    @Transactional(readOnly = true)
    public java.util.Map<String, Long> countByActiveFlag() {
        java.util.Map<String, Long> map = new java.util.LinkedHashMap<>();
        map.put("active", repository.countByIsActiveTrue());
        map.put("inactive", repository.count() - repository.countByIsActiveTrue());
        return map;
    }

}
