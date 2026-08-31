package com.domainverse.service.impl.proptech;

import com.domainverse.dto.PageResponse;
import com.domainverse.dto.proptech.TenantDto;
import com.domainverse.entity.proptech.Tenant;
import com.domainverse.exception.ResourceNotFoundException;
import com.domainverse.repository.proptech.TenantRepository;
import com.domainverse.service.proptech.TenantService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class TenantServiceImpl implements TenantService {

    private final TenantRepository repository;

    public TenantServiceImpl(TenantRepository repository) { this.repository = repository; }

    @Override @Transactional(readOnly = true)
    public PageResponse<TenantDto> getAll(Pageable pageable) {
        return PageResponse.from(repository.findByIsActiveTrue(pageable).map(TenantDto::fromEntity));
    }

    @Override @Transactional(readOnly = true)
    public TenantDto getById(Long id) { return TenantDto.fromEntity(find(id)); }

    @Override @Transactional
    public TenantDto create(TenantDto request) {
        Tenant e = Tenant.builder().build(); map(request, e); e.setIsActive(true);
        return TenantDto.fromEntity(repository.save(e));
    }

    @Override @Transactional
    public TenantDto update(Long id, TenantDto request) {
        Tenant e = find(id); map(request, e); return TenantDto.fromEntity(repository.save(e));
    }

    @Override @Transactional
    public void delete(Long id) { Tenant e = find(id); e.setIsActive(false); repository.save(e); }

    private Tenant find(Long id) {
        return repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Tenant", "id", id));
    }

    private void map(TenantDto dto, Tenant entity) {
        if (dto.getTenantCode() != null) entity.setTenantCode(dto.getTenantCode());
        if (dto.getFirstName() != null) entity.setFirstName(dto.getFirstName());
        if (dto.getLastName() != null) entity.setLastName(dto.getLastName());
        if (dto.getEmail() != null) entity.setEmail(dto.getEmail());
        if (dto.getPhone() != null) entity.setPhone(dto.getPhone());
        if (dto.getPropertyId() != null) entity.setPropertyId(dto.getPropertyId());
        if (dto.getLeaseStart() != null) entity.setLeaseStart(dto.getLeaseStart());
        if (dto.getLeaseEnd() != null) entity.setLeaseEnd(dto.getLeaseEnd());
        if (dto.getRentAmount() != null) entity.setRentAmount(dto.getRentAmount());
        if (dto.getStatus() != null) { try { entity.setStatus(Tenant.TenantStatus.valueOf(dto.getStatus())); } catch (Exception ignored) {} }
    }

    @Transactional(readOnly = true)
    public long countActive() {
        return repository.countByIsActiveTrue();
    }

    @Transactional(readOnly = true)
    public java.util.List<TenantDto> listActive() {
        return repository.findByIsActiveTrue().stream()
                .map(TenantDto::fromEntity)
                .collect(java.util.stream.Collectors.toList());
    }

    @Transactional
    public TenantDto activate(Long id) {
        Tenant entity = find(id);
        entity.setIsActive(true);
        return TenantDto.fromEntity(repository.save(entity));
    }

    @Transactional
    public TenantDto deactivate(Long id) {
        Tenant entity = find(id);
        entity.setIsActive(false);
        return TenantDto.fromEntity(repository.save(entity));
    }

    @Transactional(readOnly = true)
    public boolean exists(Long id) {
        return repository.existsById(id);
    }

    @Transactional
    public java.util.List<TenantDto> createBulk(java.util.List<TenantDto> requests) {
        java.util.List<TenantDto> results = new java.util.ArrayList<>();
        for (TenantDto req : requests) {
            results.add(create(req));
        }
        return results;
    }

    @Transactional(readOnly = true)
    public org.springframework.data.domain.Page<TenantDto> search(
            String keyword, org.springframework.data.domain.Pageable pageable) {
        // Default: return active page; domain-specific search can override
        return repository.findByIsActiveTrue(pageable).map(TenantDto::fromEntity);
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
    public java.util.List<TenantDto> findRecent(int limit) {
        org.springframework.data.domain.Pageable pageable =
                org.springframework.data.domain.PageRequest.of(0, Math.max(1, Math.min(limit, 100)),
                        org.springframework.data.domain.Sort.by("id").descending());
        return repository.findByIsActiveTrue(pageable).map(TenantDto::fromEntity).getContent();
    }

    @Transactional(readOnly = true)
    public java.util.Optional<TenantDto> findFirstActive() {
        return repository.findByIsActiveTrue().stream().findFirst().map(TenantDto::fromEntity);
    }

    @Transactional
    public int deactivateOlderThan(java.time.LocalDateTime cutoff) {
        int count = 0;
        for (Tenant entity : repository.findAll()) {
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
    public TenantDto duplicate(Long id) {
        Tenant source = find(id);
        Tenant copy = Tenant.builder().build();
        copy.setIsActive(true);
        // Copy is domain-specific; service create path used for base fields
        return TenantDto.fromEntity(repository.save(copy));
    }

    @Transactional(readOnly = true)
    public java.util.Map<String, Long> countByActiveFlag() {
        java.util.Map<String, Long> map = new java.util.LinkedHashMap<>();
        map.put("active", repository.countByIsActiveTrue());
        map.put("inactive", repository.count() - repository.countByIsActiveTrue());
        return map;
    }

}
