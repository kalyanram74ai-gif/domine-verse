package com.domainverse.service.impl.cybersecurity;

import com.domainverse.dto.PageResponse;
import com.domainverse.dto.cybersecurity.SecurityAlertDto;
import com.domainverse.entity.cybersecurity.SecurityAlert;
import com.domainverse.exception.ResourceNotFoundException;
import com.domainverse.repository.cybersecurity.SecurityAlertRepository;
import com.domainverse.service.cybersecurity.SecurityAlertService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class SecurityAlertServiceImpl implements SecurityAlertService {

    private final SecurityAlertRepository repository;

    public SecurityAlertServiceImpl(SecurityAlertRepository repository) {
        this.repository = repository;
    }

    @Override
    @Transactional(readOnly = true)
    public PageResponse<SecurityAlertDto> getAll(Pageable pageable) {
        Page<SecurityAlert> page = repository.findByIsActiveTrue(pageable);
        return PageResponse.from(page.map(SecurityAlertDto::fromEntity));
    }

    @Override
    @Transactional(readOnly = true)
    public SecurityAlertDto getById(Long id) {
        return SecurityAlertDto.fromEntity(find(id));
    }

    @Override
    @Transactional
    public SecurityAlertDto create(SecurityAlertDto request) {
        SecurityAlert entity = SecurityAlert.builder().build();
        mapDtoToEntity(request, entity);
        entity.setIsActive(true);
        return SecurityAlertDto.fromEntity(repository.save(entity));
    }

    @Override
    @Transactional
    public SecurityAlertDto update(Long id, SecurityAlertDto request) {
        SecurityAlert entity = find(id);
        mapDtoToEntity(request, entity);
        return SecurityAlertDto.fromEntity(repository.save(entity));
    }

    @Override
    @Transactional
    public void delete(Long id) {
        SecurityAlert entity = find(id);
        entity.setIsActive(false);
        repository.save(entity);
    }

    private SecurityAlert find(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("SecurityAlert", "id", id));
    }

    private void mapDtoToEntity(SecurityAlertDto dto, SecurityAlert entity) {
        if (dto.getAlertCode() != null) entity.setAlertCode(dto.getAlertCode());
        if (dto.getTitle() != null) entity.setTitle(dto.getTitle());
        if (dto.getMessage() != null) entity.setMessage(dto.getMessage());
        if (dto.getSeverity() != null) {
            try { entity.setSeverity(SecurityAlert.AlertSeverity.valueOf(dto.getSeverity())); } catch (Exception ignored) {}
        }
        if (dto.getSource() != null) entity.setSource(dto.getSource());
        if (dto.getStatus() != null) {
            try { entity.setStatus(SecurityAlert.AlertStatus.valueOf(dto.getStatus())); } catch (Exception ignored) {}
        }
        if (dto.getTriggeredAt() != null) entity.setTriggeredAt(dto.getTriggeredAt());
        if (dto.getAcknowledgedAt() != null) entity.setAcknowledgedAt(dto.getAcknowledgedAt());
        if (dto.getAcknowledgedBy() != null) entity.setAcknowledgedBy(dto.getAcknowledgedBy());
        if (dto.getRelatedIncidentId() != null) entity.setRelatedIncidentId(dto.getRelatedIncidentId());
    }

    @Transactional(readOnly = true)
    public long countActive() {
        return repository.countByIsActiveTrue();
    }

    @Transactional(readOnly = true)
    public java.util.List<SecurityAlertDto> listActive() {
        return repository.findByIsActiveTrue().stream()
                .map(SecurityAlertDto::fromEntity)
                .collect(java.util.stream.Collectors.toList());
    }

    @Transactional
    public SecurityAlertDto activate(Long id) {
        SecurityAlert entity = find(id);
        entity.setIsActive(true);
        return SecurityAlertDto.fromEntity(repository.save(entity));
    }

    @Transactional
    public SecurityAlertDto deactivate(Long id) {
        SecurityAlert entity = find(id);
        entity.setIsActive(false);
        return SecurityAlertDto.fromEntity(repository.save(entity));
    }

    @Transactional(readOnly = true)
    public boolean exists(Long id) {
        return repository.existsById(id);
    }

    @Transactional
    public java.util.List<SecurityAlertDto> createBulk(java.util.List<SecurityAlertDto> requests) {
        java.util.List<SecurityAlertDto> results = new java.util.ArrayList<>();
        for (SecurityAlertDto req : requests) {
            results.add(create(req));
        }
        return results;
    }

    @Transactional(readOnly = true)
    public org.springframework.data.domain.Page<SecurityAlertDto> search(
            String keyword, org.springframework.data.domain.Pageable pageable) {
        // Default: return active page; domain-specific search can override
        return repository.findByIsActiveTrue(pageable).map(SecurityAlertDto::fromEntity);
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
    public java.util.List<SecurityAlertDto> findRecent(int limit) {
        org.springframework.data.domain.Pageable pageable =
                org.springframework.data.domain.PageRequest.of(0, Math.max(1, Math.min(limit, 100)),
                        org.springframework.data.domain.Sort.by("id").descending());
        return repository.findByIsActiveTrue(pageable).map(SecurityAlertDto::fromEntity).getContent();
    }

    @Transactional(readOnly = true)
    public java.util.Optional<SecurityAlertDto> findFirstActive() {
        return repository.findByIsActiveTrue().stream().findFirst().map(SecurityAlertDto::fromEntity);
    }

    @Transactional
    public int deactivateOlderThan(java.time.LocalDateTime cutoff) {
        int count = 0;
        for (SecurityAlert entity : repository.findAll()) {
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
    public SecurityAlertDto duplicate(Long id) {
        SecurityAlert source = find(id);
        SecurityAlert copy = SecurityAlert.builder().build();
        copy.setIsActive(true);
        // Copy is domain-specific; service create path used for base fields
        return SecurityAlertDto.fromEntity(repository.save(copy));
    }

    @Transactional(readOnly = true)
    public java.util.Map<String, Long> countByActiveFlag() {
        java.util.Map<String, Long> map = new java.util.LinkedHashMap<>();
        map.put("active", repository.countByIsActiveTrue());
        map.put("inactive", repository.count() - repository.countByIsActiveTrue());
        return map;
    }

}
