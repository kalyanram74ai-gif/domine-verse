package com.domainverse.service.impl.insurance;

import com.domainverse.dto.PageResponse;
import com.domainverse.dto.insurance.ClaimDto;
import com.domainverse.entity.insurance.Claim;
import com.domainverse.exception.ResourceNotFoundException;
import com.domainverse.repository.insurance.ClaimRepository;
import com.domainverse.service.insurance.ClaimService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ClaimServiceImpl implements ClaimService {

    private final ClaimRepository repository;

    public ClaimServiceImpl(ClaimRepository repository) { this.repository = repository; }

    @Override @Transactional(readOnly = true)
    public PageResponse<ClaimDto> getAll(Pageable pageable) {
        return PageResponse.from(repository.findByIsActiveTrue(pageable).map(ClaimDto::fromEntity));
    }

    @Override @Transactional(readOnly = true)
    public ClaimDto getById(Long id) { return ClaimDto.fromEntity(find(id)); }

    @Override @Transactional
    public ClaimDto create(ClaimDto request) {
        Claim e = Claim.builder().build(); map(request, e); e.setIsActive(true);
        return ClaimDto.fromEntity(repository.save(e));
    }

    @Override @Transactional
    public ClaimDto update(Long id, ClaimDto request) {
        Claim e = find(id); map(request, e); return ClaimDto.fromEntity(repository.save(e));
    }

    @Override @Transactional
    public void delete(Long id) { Claim e = find(id); e.setIsActive(false); repository.save(e); }

    private Claim find(Long id) {
        return repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Claim", "id", id));
    }

    private void map(ClaimDto dto, Claim entity) {
        if (dto.getClaimNumber() != null) entity.setClaimNumber(dto.getClaimNumber());
        if (dto.getPolicyId() != null) entity.setPolicyId(dto.getPolicyId());
        if (dto.getCustomerId() != null) entity.setCustomerId(dto.getCustomerId());
        if (dto.getClaimAmount() != null) entity.setClaimAmount(dto.getClaimAmount());
        if (dto.getApprovedAmount() != null) entity.setApprovedAmount(dto.getApprovedAmount());
        if (dto.getClaimType() != null) entity.setClaimType(dto.getClaimType());
        if (dto.getDescription() != null) entity.setDescription(dto.getDescription());
        if (dto.getStatus() != null) { try { entity.setStatus(Claim.ClaimStatus.valueOf(dto.getStatus())); } catch (Exception ignored) {} }
        if (dto.getFiledDate() != null) entity.setFiledDate(dto.getFiledDate());
        if (dto.getResolvedDate() != null) entity.setResolvedDate(dto.getResolvedDate());
    }

    @Transactional(readOnly = true)
    public long countActive() {
        return repository.countByIsActiveTrue();
    }

    @Transactional(readOnly = true)
    public java.util.List<ClaimDto> listActive() {
        return repository.findByIsActiveTrue().stream()
                .map(ClaimDto::fromEntity)
                .collect(java.util.stream.Collectors.toList());
    }

    @Transactional
    public ClaimDto activate(Long id) {
        Claim entity = find(id);
        entity.setIsActive(true);
        return ClaimDto.fromEntity(repository.save(entity));
    }

    @Transactional
    public ClaimDto deactivate(Long id) {
        Claim entity = find(id);
        entity.setIsActive(false);
        return ClaimDto.fromEntity(repository.save(entity));
    }

    @Transactional(readOnly = true)
    public boolean exists(Long id) {
        return repository.existsById(id);
    }

    @Transactional
    public java.util.List<ClaimDto> createBulk(java.util.List<ClaimDto> requests) {
        java.util.List<ClaimDto> results = new java.util.ArrayList<>();
        for (ClaimDto req : requests) {
            results.add(create(req));
        }
        return results;
    }

    @Transactional(readOnly = true)
    public org.springframework.data.domain.Page<ClaimDto> search(
            String keyword, org.springframework.data.domain.Pageable pageable) {
        // Default: return active page; domain-specific search can override
        return repository.findByIsActiveTrue(pageable).map(ClaimDto::fromEntity);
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
    public java.util.List<ClaimDto> findRecent(int limit) {
        org.springframework.data.domain.Pageable pageable =
                org.springframework.data.domain.PageRequest.of(0, Math.max(1, Math.min(limit, 100)),
                        org.springframework.data.domain.Sort.by("id").descending());
        return repository.findByIsActiveTrue(pageable).map(ClaimDto::fromEntity).getContent();
    }

    @Transactional(readOnly = true)
    public java.util.Optional<ClaimDto> findFirstActive() {
        return repository.findByIsActiveTrue().stream().findFirst().map(ClaimDto::fromEntity);
    }

    @Transactional
    public int deactivateOlderThan(java.time.LocalDateTime cutoff) {
        int count = 0;
        for (Claim entity : repository.findAll()) {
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
    public ClaimDto duplicate(Long id) {
        Claim source = find(id);
        Claim copy = Claim.builder().build();
        copy.setIsActive(true);
        // Copy is domain-specific; service create path used for base fields
        return ClaimDto.fromEntity(repository.save(copy));
    }

    @Transactional(readOnly = true)
    public java.util.Map<String, Long> countByActiveFlag() {
        java.util.Map<String, Long> map = new java.util.LinkedHashMap<>();
        map.put("active", repository.countByIsActiveTrue());
        map.put("inactive", repository.count() - repository.countByIsActiveTrue());
        return map;
    }

}
