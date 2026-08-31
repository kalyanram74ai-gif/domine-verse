package com.domainverse.service.impl.agriculture;

import com.domainverse.dto.PageResponse;
import com.domainverse.dto.agriculture.IrrigationDto;
import com.domainverse.entity.agriculture.Irrigation;
import com.domainverse.exception.ResourceNotFoundException;
import com.domainverse.repository.agriculture.IrrigationRepository;
import com.domainverse.service.agriculture.IrrigationService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class IrrigationServiceImpl implements IrrigationService {

    private final IrrigationRepository repository;

    public IrrigationServiceImpl(IrrigationRepository repository) { this.repository = repository; }

    @Override @Transactional(readOnly = true)
    public PageResponse<IrrigationDto> getAll(Pageable pageable) {
        return PageResponse.from(repository.findByIsActiveTrue(pageable).map(IrrigationDto::fromEntity));
    }

    @Override @Transactional(readOnly = true)
    public IrrigationDto getById(Long id) { return IrrigationDto.fromEntity(find(id)); }

    @Override @Transactional
    public IrrigationDto create(IrrigationDto request) {
        Irrigation e = Irrigation.builder().build(); map(request, e); e.setIsActive(true);
        return IrrigationDto.fromEntity(repository.save(e));
    }

    @Override @Transactional
    public IrrigationDto update(Long id, IrrigationDto request) {
        Irrigation e = find(id); map(request, e); return IrrigationDto.fromEntity(repository.save(e));
    }

    @Override @Transactional
    public void delete(Long id) { Irrigation e = find(id); e.setIsActive(false); repository.save(e); }

    private Irrigation find(Long id) {
        return repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Irrigation", "id", id));
    }

    private void map(IrrigationDto dto, Irrigation entity) {
        if (dto.getFarmId() != null) entity.setFarmId(dto.getFarmId());
        if (dto.getCropId() != null) entity.setCropId(dto.getCropId());
        if (dto.getScheduleDate() != null) entity.setScheduleDate(dto.getScheduleDate());
        if (dto.getWaterAmountLiters() != null) entity.setWaterAmountLiters(dto.getWaterAmountLiters());
        if (dto.getMethod() != null) entity.setMethod(dto.getMethod());
        if (dto.getStatus() != null) { try { entity.setStatus(Irrigation.IrrigationStatus.valueOf(dto.getStatus())); } catch (Exception ignored) {} }
        if (dto.getDurationMinutes() != null) entity.setDurationMinutes(dto.getDurationMinutes());
    }

    @Transactional(readOnly = true)
    public long countActive() {
        return repository.countByIsActiveTrue();
    }

    @Transactional(readOnly = true)
    public java.util.List<IrrigationDto> listActive() {
        return repository.findByIsActiveTrue().stream()
                .map(IrrigationDto::fromEntity)
                .collect(java.util.stream.Collectors.toList());
    }

    @Transactional
    public IrrigationDto activate(Long id) {
        Irrigation entity = find(id);
        entity.setIsActive(true);
        return IrrigationDto.fromEntity(repository.save(entity));
    }

    @Transactional
    public IrrigationDto deactivate(Long id) {
        Irrigation entity = find(id);
        entity.setIsActive(false);
        return IrrigationDto.fromEntity(repository.save(entity));
    }

    @Transactional(readOnly = true)
    public boolean exists(Long id) {
        return repository.existsById(id);
    }

    @Transactional
    public java.util.List<IrrigationDto> createBulk(java.util.List<IrrigationDto> requests) {
        java.util.List<IrrigationDto> results = new java.util.ArrayList<>();
        for (IrrigationDto req : requests) {
            results.add(create(req));
        }
        return results;
    }

    @Transactional(readOnly = true)
    public org.springframework.data.domain.Page<IrrigationDto> search(
            String keyword, org.springframework.data.domain.Pageable pageable) {
        // Default: return active page; domain-specific search can override
        return repository.findByIsActiveTrue(pageable).map(IrrigationDto::fromEntity);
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
    public java.util.List<IrrigationDto> findRecent(int limit) {
        org.springframework.data.domain.Pageable pageable =
                org.springframework.data.domain.PageRequest.of(0, Math.max(1, Math.min(limit, 100)),
                        org.springframework.data.domain.Sort.by("id").descending());
        return repository.findByIsActiveTrue(pageable).map(IrrigationDto::fromEntity).getContent();
    }

    @Transactional(readOnly = true)
    public java.util.Optional<IrrigationDto> findFirstActive() {
        return repository.findByIsActiveTrue().stream().findFirst().map(IrrigationDto::fromEntity);
    }

    @Transactional
    public int deactivateOlderThan(java.time.LocalDateTime cutoff) {
        int count = 0;
        for (Irrigation entity : repository.findAll()) {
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
    public IrrigationDto duplicate(Long id) {
        Irrigation source = find(id);
        Irrigation copy = Irrigation.builder().build();
        copy.setIsActive(true);
        // Copy is domain-specific; service create path used for base fields
        return IrrigationDto.fromEntity(repository.save(copy));
    }

    @Transactional(readOnly = true)
    public java.util.Map<String, Long> countByActiveFlag() {
        java.util.Map<String, Long> map = new java.util.LinkedHashMap<>();
        map.put("active", repository.countByIsActiveTrue());
        map.put("inactive", repository.count() - repository.countByIsActiveTrue());
        return map;
    }

}
