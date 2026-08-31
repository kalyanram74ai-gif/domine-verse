package com.domainverse.service.impl.proptech;

import com.domainverse.dto.PageResponse;
import com.domainverse.dto.proptech.MaintenanceRequestDto;
import com.domainverse.entity.proptech.MaintenanceRequest;
import com.domainverse.exception.ResourceNotFoundException;
import com.domainverse.repository.proptech.MaintenanceRequestRepository;
import com.domainverse.service.proptech.MaintenanceRequestService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class MaintenanceRequestServiceImpl implements MaintenanceRequestService {

    private final MaintenanceRequestRepository repository;

    public MaintenanceRequestServiceImpl(MaintenanceRequestRepository repository) { this.repository = repository; }

    @Override @Transactional(readOnly = true)
    public PageResponse<MaintenanceRequestDto> getAll(Pageable pageable) {
        return PageResponse.from(repository.findByIsActiveTrue(pageable).map(MaintenanceRequestDto::fromEntity));
    }

    @Override @Transactional(readOnly = true)
    public MaintenanceRequestDto getById(Long id) { return MaintenanceRequestDto.fromEntity(find(id)); }

    @Override @Transactional
    public MaintenanceRequestDto create(MaintenanceRequestDto request) {
        MaintenanceRequest e = MaintenanceRequest.builder().build(); map(request, e); e.setIsActive(true);
        return MaintenanceRequestDto.fromEntity(repository.save(e));
    }

    @Override @Transactional
    public MaintenanceRequestDto update(Long id, MaintenanceRequestDto request) {
        MaintenanceRequest e = find(id); map(request, e); return MaintenanceRequestDto.fromEntity(repository.save(e));
    }

    @Override @Transactional
    public void delete(Long id) { MaintenanceRequest e = find(id); e.setIsActive(false); repository.save(e); }

    private MaintenanceRequest find(Long id) {
        return repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("MaintenanceRequest", "id", id));
    }

    private void map(MaintenanceRequestDto dto, MaintenanceRequest entity) {
        if (dto.getPropertyId() != null) entity.setPropertyId(dto.getPropertyId());
        if (dto.getTenantId() != null) entity.setTenantId(dto.getTenantId());
        if (dto.getTitle() != null) entity.setTitle(dto.getTitle());
        if (dto.getDescription() != null) entity.setDescription(dto.getDescription());
        if (dto.getPriority() != null) entity.setPriority(dto.getPriority());
        if (dto.getStatus() != null) { try { entity.setStatus(MaintenanceRequest.MaintenanceStatus.valueOf(dto.getStatus())); } catch (Exception ignored) {} }
        if (dto.getRequestedAt() != null) entity.setRequestedAt(dto.getRequestedAt());
        if (dto.getCompletedAt() != null) entity.setCompletedAt(dto.getCompletedAt());
    }

    @Transactional(readOnly = true)
    public long countActive() {
        return repository.countByIsActiveTrue();
    }

    @Transactional(readOnly = true)
    public java.util.List<MaintenanceRequestDto> listActive() {
        return repository.findByIsActiveTrue().stream()
                .map(MaintenanceRequestDto::fromEntity)
                .collect(java.util.stream.Collectors.toList());
    }

    @Transactional
    public MaintenanceRequestDto activate(Long id) {
        MaintenanceRequest entity = find(id);
        entity.setIsActive(true);
        return MaintenanceRequestDto.fromEntity(repository.save(entity));
    }

    @Transactional
    public MaintenanceRequestDto deactivate(Long id) {
        MaintenanceRequest entity = find(id);
        entity.setIsActive(false);
        return MaintenanceRequestDto.fromEntity(repository.save(entity));
    }

    @Transactional(readOnly = true)
    public boolean exists(Long id) {
        return repository.existsById(id);
    }

    @Transactional
    public java.util.List<MaintenanceRequestDto> createBulk(java.util.List<MaintenanceRequestDto> requests) {
        java.util.List<MaintenanceRequestDto> results = new java.util.ArrayList<>();
        for (MaintenanceRequestDto req : requests) {
            results.add(create(req));
        }
        return results;
    }

    @Transactional(readOnly = true)
    public org.springframework.data.domain.Page<MaintenanceRequestDto> search(
            String keyword, org.springframework.data.domain.Pageable pageable) {
        // Default: return active page; domain-specific search can override
        return repository.findByIsActiveTrue(pageable).map(MaintenanceRequestDto::fromEntity);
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
    public java.util.List<MaintenanceRequestDto> findRecent(int limit) {
        org.springframework.data.domain.Pageable pageable =
                org.springframework.data.domain.PageRequest.of(0, Math.max(1, Math.min(limit, 100)),
                        org.springframework.data.domain.Sort.by("id").descending());
        return repository.findByIsActiveTrue(pageable).map(MaintenanceRequestDto::fromEntity).getContent();
    }

    @Transactional(readOnly = true)
    public java.util.Optional<MaintenanceRequestDto> findFirstActive() {
        return repository.findByIsActiveTrue().stream().findFirst().map(MaintenanceRequestDto::fromEntity);
    }

    @Transactional
    public int deactivateOlderThan(java.time.LocalDateTime cutoff) {
        int count = 0;
        for (MaintenanceRequest entity : repository.findAll()) {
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
    public MaintenanceRequestDto duplicate(Long id) {
        MaintenanceRequest source = find(id);
        MaintenanceRequest copy = MaintenanceRequest.builder().build();
        copy.setIsActive(true);
        // Copy is domain-specific; service create path used for base fields
        return MaintenanceRequestDto.fromEntity(repository.save(copy));
    }

    @Transactional(readOnly = true)
    public java.util.Map<String, Long> countByActiveFlag() {
        java.util.Map<String, Long> map = new java.util.LinkedHashMap<>();
        map.put("active", repository.countByIsActiveTrue());
        map.put("inactive", repository.count() - repository.countByIsActiveTrue());
        return map;
    }

}
