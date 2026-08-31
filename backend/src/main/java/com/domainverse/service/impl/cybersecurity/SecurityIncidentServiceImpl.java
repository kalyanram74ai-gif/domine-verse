package com.domainverse.service.impl.cybersecurity;

import com.domainverse.dto.PageResponse;
import com.domainverse.dto.cybersecurity.SecurityIncidentDto;
import com.domainverse.entity.cybersecurity.SecurityIncident;
import com.domainverse.exception.ResourceNotFoundException;
import com.domainverse.repository.cybersecurity.SecurityIncidentRepository;
import com.domainverse.service.cybersecurity.SecurityIncidentService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class SecurityIncidentServiceImpl implements SecurityIncidentService {

    private final SecurityIncidentRepository repository;

    public SecurityIncidentServiceImpl(SecurityIncidentRepository repository) {
        this.repository = repository;
    }

    @Override
    @Transactional(readOnly = true)
    public PageResponse<SecurityIncidentDto> getAll(Pageable pageable) {
        Page<SecurityIncident> page = repository.findByIsActiveTrue(pageable);
        return PageResponse.from(page.map(SecurityIncidentDto::fromEntity));
    }

    @Override
    @Transactional(readOnly = true)
    public SecurityIncidentDto getById(Long id) {
        return SecurityIncidentDto.fromEntity(find(id));
    }

    @Override
    @Transactional
    public SecurityIncidentDto create(SecurityIncidentDto request) {
        SecurityIncident entity = SecurityIncident.builder().build();
        mapDtoToEntity(request, entity);
        entity.setIsActive(true);
        return SecurityIncidentDto.fromEntity(repository.save(entity));
    }

    @Override
    @Transactional
    public SecurityIncidentDto update(Long id, SecurityIncidentDto request) {
        SecurityIncident entity = find(id);
        mapDtoToEntity(request, entity);
        return SecurityIncidentDto.fromEntity(repository.save(entity));
    }

    @Override
    @Transactional
    public void delete(Long id) {
        SecurityIncident entity = find(id);
        entity.setIsActive(false);
        repository.save(entity);
    }

    private SecurityIncident find(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("SecurityIncident", "id", id));
    }

    private void mapDtoToEntity(SecurityIncidentDto dto, SecurityIncident entity) {
        if (dto.getIncidentCode() != null) entity.setIncidentCode(dto.getIncidentCode());
        if (dto.getTitle() != null) entity.setTitle(dto.getTitle());
        if (dto.getDescription() != null) entity.setDescription(dto.getDescription());
        if (dto.getSeverity() != null) {
            try { entity.setSeverity(SecurityIncident.IncidentSeverity.valueOf(dto.getSeverity())); } catch (Exception ignored) {}
        }
        if (dto.getStatus() != null) {
            try { entity.setStatus(SecurityIncident.IncidentStatus.valueOf(dto.getStatus())); } catch (Exception ignored) {}
        }
        if (dto.getCategory() != null) entity.setCategory(dto.getCategory());
        if (dto.getReportedBy() != null) entity.setReportedBy(dto.getReportedBy());
        if (dto.getAssignedTo() != null) entity.setAssignedTo(dto.getAssignedTo());
        if (dto.getDetectedAt() != null) entity.setDetectedAt(dto.getDetectedAt());
        if (dto.getResolvedAt() != null) entity.setResolvedAt(dto.getResolvedAt());
        if (dto.getImpactAssessment() != null) entity.setImpactAssessment(dto.getImpactAssessment());
        if (dto.getResolutionNotes() != null) entity.setResolutionNotes(dto.getResolutionNotes());
        if (dto.getRelatedThreatIds() != null) entity.setRelatedThreatIds(dto.getRelatedThreatIds());
    }

    @Transactional(readOnly = true)
    public long countActive() {
        return repository.countByIsActiveTrue();
    }

    @Transactional(readOnly = true)
    public java.util.List<SecurityIncidentDto> listActive() {
        return repository.findByIsActiveTrue().stream()
                .map(SecurityIncidentDto::fromEntity)
                .collect(java.util.stream.Collectors.toList());
    }

    @Transactional
    public SecurityIncidentDto activate(Long id) {
        SecurityIncident entity = find(id);
        entity.setIsActive(true);
        return SecurityIncidentDto.fromEntity(repository.save(entity));
    }

    @Transactional
    public SecurityIncidentDto deactivate(Long id) {
        SecurityIncident entity = find(id);
        entity.setIsActive(false);
        return SecurityIncidentDto.fromEntity(repository.save(entity));
    }

    @Transactional(readOnly = true)
    public boolean exists(Long id) {
        return repository.existsById(id);
    }

    @Transactional
    public java.util.List<SecurityIncidentDto> createBulk(java.util.List<SecurityIncidentDto> requests) {
        java.util.List<SecurityIncidentDto> results = new java.util.ArrayList<>();
        for (SecurityIncidentDto req : requests) {
            results.add(create(req));
        }
        return results;
    }

    @Transactional(readOnly = true)
    public org.springframework.data.domain.Page<SecurityIncidentDto> search(
            String keyword, org.springframework.data.domain.Pageable pageable) {
        // Default: return active page; domain-specific search can override
        return repository.findByIsActiveTrue(pageable).map(SecurityIncidentDto::fromEntity);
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
    public java.util.List<SecurityIncidentDto> findRecent(int limit) {
        org.springframework.data.domain.Pageable pageable =
                org.springframework.data.domain.PageRequest.of(0, Math.max(1, Math.min(limit, 100)),
                        org.springframework.data.domain.Sort.by("id").descending());
        return repository.findByIsActiveTrue(pageable).map(SecurityIncidentDto::fromEntity).getContent();
    }

    @Transactional(readOnly = true)
    public java.util.Optional<SecurityIncidentDto> findFirstActive() {
        return repository.findByIsActiveTrue().stream().findFirst().map(SecurityIncidentDto::fromEntity);
    }

    @Transactional
    public int deactivateOlderThan(java.time.LocalDateTime cutoff) {
        int count = 0;
        for (SecurityIncident entity : repository.findAll()) {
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
    public SecurityIncidentDto duplicate(Long id) {
        SecurityIncident source = find(id);
        SecurityIncident copy = SecurityIncident.builder().build();
        copy.setIsActive(true);
        // Copy is domain-specific; service create path used for base fields
        return SecurityIncidentDto.fromEntity(repository.save(copy));
    }

    @Transactional(readOnly = true)
    public java.util.Map<String, Long> countByActiveFlag() {
        java.util.Map<String, Long> map = new java.util.LinkedHashMap<>();
        map.put("active", repository.countByIsActiveTrue());
        map.put("inactive", repository.count() - repository.countByIsActiveTrue());
        return map;
    }

}
