package com.domainverse.service.impl.cybersecurity;

import com.domainverse.dto.PageResponse;
import com.domainverse.dto.cybersecurity.ThreatDto;
import com.domainverse.entity.cybersecurity.Threat;
import com.domainverse.exception.ResourceNotFoundException;
import com.domainverse.repository.cybersecurity.ThreatRepository;
import com.domainverse.service.cybersecurity.ThreatService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ThreatServiceImpl implements ThreatService {

    private final ThreatRepository repository;

    public ThreatServiceImpl(ThreatRepository repository) {
        this.repository = repository;
    }

    @Override
    @Transactional(readOnly = true)
    public PageResponse<ThreatDto> getAll(Pageable pageable) {
        Page<Threat> page = repository.findByIsActiveTrue(pageable);
        return PageResponse.from(page.map(ThreatDto::fromEntity));
    }

    @Override
    @Transactional(readOnly = true)
    public ThreatDto getById(Long id) {
        return ThreatDto.fromEntity(find(id));
    }

    @Override
    @Transactional
    public ThreatDto create(ThreatDto request) {
        Threat entity = Threat.builder().build();
        mapDtoToEntity(request, entity);
        entity.setIsActive(true);
        return ThreatDto.fromEntity(repository.save(entity));
    }

    @Override
    @Transactional
    public ThreatDto update(Long id, ThreatDto request) {
        Threat entity = find(id);
        mapDtoToEntity(request, entity);
        return ThreatDto.fromEntity(repository.save(entity));
    }

    @Override
    @Transactional
    public void delete(Long id) {
        Threat entity = find(id);
        entity.setIsActive(false);
        repository.save(entity);
    }

    private Threat find(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Threat", "id", id));
    }

    private void mapDtoToEntity(ThreatDto dto, Threat entity) {
        if (dto.getThreatCode() != null) entity.setThreatCode(dto.getThreatCode());
        if (dto.getTitle() != null) entity.setTitle(dto.getTitle());
        if (dto.getDescription() != null) entity.setDescription(dto.getDescription());
        if (dto.getThreatType() != null) entity.setThreatType(dto.getThreatType());
        if (dto.getSeverity() != null) {
            try { entity.setSeverity(Threat.ThreatSeverity.valueOf(dto.getSeverity())); } catch (Exception ignored) {}
        }
        if (dto.getSourceIp() != null) entity.setSourceIp(dto.getSourceIp());
        if (dto.getTargetSystem() != null) entity.setTargetSystem(dto.getTargetSystem());
        if (dto.getDetectedAt() != null) entity.setDetectedAt(dto.getDetectedAt());
        if (dto.getStatus() != null) {
            try { entity.setStatus(Threat.ThreatStatus.valueOf(dto.getStatus())); } catch (Exception ignored) {}
        }
        if (dto.getRiskScore() != null) entity.setRiskScore(dto.getRiskScore());
        if (dto.getMitreAttackId() != null) entity.setMitreAttackId(dto.getMitreAttackId());
        if (dto.getIndicators() != null) entity.setIndicators(dto.getIndicators());
        if (dto.getAffectedAssets() != null) entity.setAffectedAssets(dto.getAffectedAssets());
    }

    @Transactional(readOnly = true)
    public long countActive() {
        return repository.countByIsActiveTrue();
    }

    @Transactional(readOnly = true)
    public java.util.List<ThreatDto> listActive() {
        return repository.findByIsActiveTrue().stream()
                .map(ThreatDto::fromEntity)
                .collect(java.util.stream.Collectors.toList());
    }

    @Transactional
    public ThreatDto activate(Long id) {
        Threat entity = find(id);
        entity.setIsActive(true);
        return ThreatDto.fromEntity(repository.save(entity));
    }

    @Transactional
    public ThreatDto deactivate(Long id) {
        Threat entity = find(id);
        entity.setIsActive(false);
        return ThreatDto.fromEntity(repository.save(entity));
    }

    @Transactional(readOnly = true)
    public boolean exists(Long id) {
        return repository.existsById(id);
    }

    @Transactional
    public java.util.List<ThreatDto> createBulk(java.util.List<ThreatDto> requests) {
        java.util.List<ThreatDto> results = new java.util.ArrayList<>();
        for (ThreatDto req : requests) {
            results.add(create(req));
        }
        return results;
    }

    @Transactional(readOnly = true)
    public org.springframework.data.domain.Page<ThreatDto> search(
            String keyword, org.springframework.data.domain.Pageable pageable) {
        // Default: return active page; domain-specific search can override
        return repository.findByIsActiveTrue(pageable).map(ThreatDto::fromEntity);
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
    public java.util.List<ThreatDto> findRecent(int limit) {
        org.springframework.data.domain.Pageable pageable =
                org.springframework.data.domain.PageRequest.of(0, Math.max(1, Math.min(limit, 100)),
                        org.springframework.data.domain.Sort.by("id").descending());
        return repository.findByIsActiveTrue(pageable).map(ThreatDto::fromEntity).getContent();
    }

    @Transactional(readOnly = true)
    public java.util.Optional<ThreatDto> findFirstActive() {
        return repository.findByIsActiveTrue().stream().findFirst().map(ThreatDto::fromEntity);
    }

    @Transactional
    public int deactivateOlderThan(java.time.LocalDateTime cutoff) {
        int count = 0;
        for (Threat entity : repository.findAll()) {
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
    public ThreatDto duplicate(Long id) {
        Threat source = find(id);
        Threat copy = Threat.builder().build();
        copy.setIsActive(true);
        // Copy is domain-specific; service create path used for base fields
        return ThreatDto.fromEntity(repository.save(copy));
    }

    @Transactional(readOnly = true)
    public java.util.Map<String, Long> countByActiveFlag() {
        java.util.Map<String, Long> map = new java.util.LinkedHashMap<>();
        map.put("active", repository.countByIsActiveTrue());
        map.put("inactive", repository.count() - repository.countByIsActiveTrue());
        return map;
    }

}
