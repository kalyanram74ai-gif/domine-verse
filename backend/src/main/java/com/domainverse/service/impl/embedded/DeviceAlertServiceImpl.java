package com.domainverse.service.impl.embedded;

import com.domainverse.dto.PageResponse;
import com.domainverse.dto.embedded.DeviceAlertDto;
import com.domainverse.entity.embedded.DeviceAlert;
import com.domainverse.exception.ResourceNotFoundException;
import com.domainverse.repository.embedded.DeviceAlertRepository;
import com.domainverse.service.embedded.DeviceAlertService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class DeviceAlertServiceImpl implements DeviceAlertService {

    private final DeviceAlertRepository repository;

    public DeviceAlertServiceImpl(DeviceAlertRepository repository) { this.repository = repository; }

    @Override @Transactional(readOnly = true)
    public PageResponse<DeviceAlertDto> getAll(Pageable pageable) {
        return PageResponse.from(repository.findByIsActiveTrue(pageable).map(DeviceAlertDto::fromEntity));
    }

    @Override @Transactional(readOnly = true)
    public DeviceAlertDto getById(Long id) { return DeviceAlertDto.fromEntity(find(id)); }

    @Override @Transactional
    public DeviceAlertDto create(DeviceAlertDto request) {
        DeviceAlert e = DeviceAlert.builder().build(); map(request, e); e.setIsActive(true);
        return DeviceAlertDto.fromEntity(repository.save(e));
    }

    @Override @Transactional
    public DeviceAlertDto update(Long id, DeviceAlertDto request) {
        DeviceAlert e = find(id); map(request, e); return DeviceAlertDto.fromEntity(repository.save(e));
    }

    @Override @Transactional
    public void delete(Long id) { DeviceAlert e = find(id); e.setIsActive(false); repository.save(e); }

    private DeviceAlert find(Long id) {
        return repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("DeviceAlert", "id", id));
    }

    private void map(DeviceAlertDto dto, DeviceAlert entity) {
        if (dto.getDeviceId() != null) entity.setDeviceId(dto.getDeviceId());
        if (dto.getAlertType() != null) entity.setAlertType(dto.getAlertType());
        if (dto.getMessage() != null) entity.setMessage(dto.getMessage());
        if (dto.getSeverity() != null) { try { entity.setSeverity(DeviceAlert.EmbedAlertSeverity.valueOf(dto.getSeverity())); } catch (Exception ignored) {} }
        if (dto.getStatus() != null) { try { entity.setStatus(DeviceAlert.EmbedAlertStatus.valueOf(dto.getStatus())); } catch (Exception ignored) {} }
        if (dto.getTriggeredAt() != null) entity.setTriggeredAt(dto.getTriggeredAt());
    }

    @Transactional(readOnly = true)
    public long countActive() {
        return repository.countByIsActiveTrue();
    }

    @Transactional(readOnly = true)
    public java.util.List<DeviceAlertDto> listActive() {
        return repository.findByIsActiveTrue().stream()
                .map(DeviceAlertDto::fromEntity)
                .collect(java.util.stream.Collectors.toList());
    }

    @Transactional
    public DeviceAlertDto activate(Long id) {
        DeviceAlert entity = find(id);
        entity.setIsActive(true);
        return DeviceAlertDto.fromEntity(repository.save(entity));
    }

    @Transactional
    public DeviceAlertDto deactivate(Long id) {
        DeviceAlert entity = find(id);
        entity.setIsActive(false);
        return DeviceAlertDto.fromEntity(repository.save(entity));
    }

    @Transactional(readOnly = true)
    public boolean exists(Long id) {
        return repository.existsById(id);
    }

    @Transactional
    public java.util.List<DeviceAlertDto> createBulk(java.util.List<DeviceAlertDto> requests) {
        java.util.List<DeviceAlertDto> results = new java.util.ArrayList<>();
        for (DeviceAlertDto req : requests) {
            results.add(create(req));
        }
        return results;
    }

    @Transactional(readOnly = true)
    public org.springframework.data.domain.Page<DeviceAlertDto> search(
            String keyword, org.springframework.data.domain.Pageable pageable) {
        // Default: return active page; domain-specific search can override
        return repository.findByIsActiveTrue(pageable).map(DeviceAlertDto::fromEntity);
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
    public java.util.List<DeviceAlertDto> findRecent(int limit) {
        org.springframework.data.domain.Pageable pageable =
                org.springframework.data.domain.PageRequest.of(0, Math.max(1, Math.min(limit, 100)),
                        org.springframework.data.domain.Sort.by("id").descending());
        return repository.findByIsActiveTrue(pageable).map(DeviceAlertDto::fromEntity).getContent();
    }

    @Transactional(readOnly = true)
    public java.util.Optional<DeviceAlertDto> findFirstActive() {
        return repository.findByIsActiveTrue().stream().findFirst().map(DeviceAlertDto::fromEntity);
    }

    @Transactional
    public int deactivateOlderThan(java.time.LocalDateTime cutoff) {
        int count = 0;
        for (DeviceAlert entity : repository.findAll()) {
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
    public DeviceAlertDto duplicate(Long id) {
        DeviceAlert source = find(id);
        DeviceAlert copy = DeviceAlert.builder().build();
        copy.setIsActive(true);
        // Copy is domain-specific; service create path used for base fields
        return DeviceAlertDto.fromEntity(repository.save(copy));
    }

    @Transactional(readOnly = true)
    public java.util.Map<String, Long> countByActiveFlag() {
        java.util.Map<String, Long> map = new java.util.LinkedHashMap<>();
        map.put("active", repository.countByIsActiveTrue());
        map.put("inactive", repository.count() - repository.countByIsActiveTrue());
        return map;
    }

}
