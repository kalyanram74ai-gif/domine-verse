package com.domainverse.service.impl.embedded;

import com.domainverse.dto.PageResponse;
import com.domainverse.dto.embedded.FirmwareDto;
import com.domainverse.entity.embedded.Firmware;
import com.domainverse.exception.ResourceNotFoundException;
import com.domainverse.repository.embedded.FirmwareRepository;
import com.domainverse.service.embedded.FirmwareService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class FirmwareServiceImpl implements FirmwareService {

    private final FirmwareRepository repository;

    public FirmwareServiceImpl(FirmwareRepository repository) { this.repository = repository; }

    @Override @Transactional(readOnly = true)
    public PageResponse<FirmwareDto> getAll(Pageable pageable) {
        return PageResponse.from(repository.findByIsActiveTrue(pageable).map(FirmwareDto::fromEntity));
    }

    @Override @Transactional(readOnly = true)
    public FirmwareDto getById(Long id) { return FirmwareDto.fromEntity(find(id)); }

    @Override @Transactional
    public FirmwareDto create(FirmwareDto request) {
        Firmware e = Firmware.builder().build(); map(request, e); e.setIsActive(true);
        return FirmwareDto.fromEntity(repository.save(e));
    }

    @Override @Transactional
    public FirmwareDto update(Long id, FirmwareDto request) {
        Firmware e = find(id); map(request, e); return FirmwareDto.fromEntity(repository.save(e));
    }

    @Override @Transactional
    public void delete(Long id) { Firmware e = find(id); e.setIsActive(false); repository.save(e); }

    private Firmware find(Long id) {
        return repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Firmware", "id", id));
    }

    private void map(FirmwareDto dto, Firmware entity) {
        if (dto.getDeviceType() != null) entity.setDeviceType(dto.getDeviceType());
        if (dto.getVersion() != null) entity.setVersion(dto.getVersion());
        if (dto.getReleaseNotes() != null) entity.setReleaseNotes(dto.getReleaseNotes());
        if (dto.getFileUrl() != null) entity.setFileUrl(dto.getFileUrl());
        if (dto.getStatus() != null) { try { entity.setStatus(Firmware.FirmwareStatus.valueOf(dto.getStatus())); } catch (Exception ignored) {} }
        if (dto.getReleasedAt() != null) entity.setReleasedAt(dto.getReleasedAt());
    }

    @Transactional(readOnly = true)
    public long countActive() {
        return repository.countByIsActiveTrue();
    }

    @Transactional(readOnly = true)
    public java.util.List<FirmwareDto> listActive() {
        return repository.findByIsActiveTrue().stream()
                .map(FirmwareDto::fromEntity)
                .collect(java.util.stream.Collectors.toList());
    }

    @Transactional
    public FirmwareDto activate(Long id) {
        Firmware entity = find(id);
        entity.setIsActive(true);
        return FirmwareDto.fromEntity(repository.save(entity));
    }

    @Transactional
    public FirmwareDto deactivate(Long id) {
        Firmware entity = find(id);
        entity.setIsActive(false);
        return FirmwareDto.fromEntity(repository.save(entity));
    }

    @Transactional(readOnly = true)
    public boolean exists(Long id) {
        return repository.existsById(id);
    }

    @Transactional
    public java.util.List<FirmwareDto> createBulk(java.util.List<FirmwareDto> requests) {
        java.util.List<FirmwareDto> results = new java.util.ArrayList<>();
        for (FirmwareDto req : requests) {
            results.add(create(req));
        }
        return results;
    }

    @Transactional(readOnly = true)
    public org.springframework.data.domain.Page<FirmwareDto> search(
            String keyword, org.springframework.data.domain.Pageable pageable) {
        // Default: return active page; domain-specific search can override
        return repository.findByIsActiveTrue(pageable).map(FirmwareDto::fromEntity);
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
    public java.util.List<FirmwareDto> findRecent(int limit) {
        org.springframework.data.domain.Pageable pageable =
                org.springframework.data.domain.PageRequest.of(0, Math.max(1, Math.min(limit, 100)),
                        org.springframework.data.domain.Sort.by("id").descending());
        return repository.findByIsActiveTrue(pageable).map(FirmwareDto::fromEntity).getContent();
    }

    @Transactional(readOnly = true)
    public java.util.Optional<FirmwareDto> findFirstActive() {
        return repository.findByIsActiveTrue().stream().findFirst().map(FirmwareDto::fromEntity);
    }

    @Transactional
    public int deactivateOlderThan(java.time.LocalDateTime cutoff) {
        int count = 0;
        for (Firmware entity : repository.findAll()) {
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
    public FirmwareDto duplicate(Long id) {
        Firmware source = find(id);
        Firmware copy = Firmware.builder().build();
        copy.setIsActive(true);
        // Copy is domain-specific; service create path used for base fields
        return FirmwareDto.fromEntity(repository.save(copy));
    }

    @Transactional(readOnly = true)
    public java.util.Map<String, Long> countByActiveFlag() {
        java.util.Map<String, Long> map = new java.util.LinkedHashMap<>();
        map.put("active", repository.countByIsActiveTrue());
        map.put("inactive", repository.count() - repository.countByIsActiveTrue());
        return map;
    }

}
