package com.domainverse.service.impl.embedded;

import com.domainverse.dto.PageResponse;
import com.domainverse.dto.embedded.SensorDataDto;
import com.domainverse.entity.embedded.SensorData;
import com.domainverse.exception.ResourceNotFoundException;
import com.domainverse.repository.embedded.SensorDataRepository;
import com.domainverse.service.embedded.SensorDataService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class SensorDataServiceImpl implements SensorDataService {

    private final SensorDataRepository repository;

    public SensorDataServiceImpl(SensorDataRepository repository) { this.repository = repository; }

    @Override @Transactional(readOnly = true)
    public PageResponse<SensorDataDto> getAll(Pageable pageable) {
        return PageResponse.from(repository.findByIsActiveTrue(pageable).map(SensorDataDto::fromEntity));
    }

    @Override @Transactional(readOnly = true)
    public SensorDataDto getById(Long id) { return SensorDataDto.fromEntity(find(id)); }

    @Override @Transactional
    public SensorDataDto create(SensorDataDto request) {
        SensorData e = SensorData.builder().build(); map(request, e); e.setIsActive(true);
        return SensorDataDto.fromEntity(repository.save(e));
    }

    @Override @Transactional
    public SensorDataDto update(Long id, SensorDataDto request) {
        SensorData e = find(id); map(request, e); return SensorDataDto.fromEntity(repository.save(e));
    }

    @Override @Transactional
    public void delete(Long id) { SensorData e = find(id); e.setIsActive(false); repository.save(e); }

    private SensorData find(Long id) {
        return repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("SensorData", "id", id));
    }

    private void map(SensorDataDto dto, SensorData entity) {
        if (dto.getDeviceId() != null) entity.setDeviceId(dto.getDeviceId());
        if (dto.getSensorType() != null) entity.setSensorType(dto.getSensorType());
        if (dto.getValue() != null) entity.setValue(dto.getValue());
        if (dto.getUnit() != null) entity.setUnit(dto.getUnit());
        if (dto.getRecordedAt() != null) entity.setRecordedAt(dto.getRecordedAt());
        if (dto.getQuality() != null) entity.setQuality(dto.getQuality());
    }

    @Transactional(readOnly = true)
    public long countActive() {
        return repository.countByIsActiveTrue();
    }

    @Transactional(readOnly = true)
    public java.util.List<SensorDataDto> listActive() {
        return repository.findByIsActiveTrue().stream()
                .map(SensorDataDto::fromEntity)
                .collect(java.util.stream.Collectors.toList());
    }

    @Transactional
    public SensorDataDto activate(Long id) {
        SensorData entity = find(id);
        entity.setIsActive(true);
        return SensorDataDto.fromEntity(repository.save(entity));
    }

    @Transactional
    public SensorDataDto deactivate(Long id) {
        SensorData entity = find(id);
        entity.setIsActive(false);
        return SensorDataDto.fromEntity(repository.save(entity));
    }

    @Transactional(readOnly = true)
    public boolean exists(Long id) {
        return repository.existsById(id);
    }

    @Transactional
    public java.util.List<SensorDataDto> createBulk(java.util.List<SensorDataDto> requests) {
        java.util.List<SensorDataDto> results = new java.util.ArrayList<>();
        for (SensorDataDto req : requests) {
            results.add(create(req));
        }
        return results;
    }

    @Transactional(readOnly = true)
    public org.springframework.data.domain.Page<SensorDataDto> search(
            String keyword, org.springframework.data.domain.Pageable pageable) {
        // Default: return active page; domain-specific search can override
        return repository.findByIsActiveTrue(pageable).map(SensorDataDto::fromEntity);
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
    public java.util.List<SensorDataDto> findRecent(int limit) {
        org.springframework.data.domain.Pageable pageable =
                org.springframework.data.domain.PageRequest.of(0, Math.max(1, Math.min(limit, 100)),
                        org.springframework.data.domain.Sort.by("id").descending());
        return repository.findByIsActiveTrue(pageable).map(SensorDataDto::fromEntity).getContent();
    }

    @Transactional(readOnly = true)
    public java.util.Optional<SensorDataDto> findFirstActive() {
        return repository.findByIsActiveTrue().stream().findFirst().map(SensorDataDto::fromEntity);
    }

    @Transactional
    public int deactivateOlderThan(java.time.LocalDateTime cutoff) {
        int count = 0;
        for (SensorData entity : repository.findAll()) {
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
    public SensorDataDto duplicate(Long id) {
        SensorData source = find(id);
        SensorData copy = SensorData.builder().build();
        copy.setIsActive(true);
        // Copy is domain-specific; service create path used for base fields
        return SensorDataDto.fromEntity(repository.save(copy));
    }

    @Transactional(readOnly = true)
    public java.util.Map<String, Long> countByActiveFlag() {
        java.util.Map<String, Long> map = new java.util.LinkedHashMap<>();
        map.put("active", repository.countByIsActiveTrue());
        map.put("inactive", repository.count() - repository.countByIsActiveTrue());
        return map;
    }

}
