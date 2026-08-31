package com.domainverse.service.impl.agriculture;

import com.domainverse.dto.PageResponse;
import com.domainverse.dto.agriculture.SoilReadingDto;
import com.domainverse.entity.agriculture.SoilReading;
import com.domainverse.exception.ResourceNotFoundException;
import com.domainverse.repository.agriculture.SoilReadingRepository;
import com.domainverse.service.agriculture.SoilReadingService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class SoilReadingServiceImpl implements SoilReadingService {

    private final SoilReadingRepository repository;

    public SoilReadingServiceImpl(SoilReadingRepository repository) { this.repository = repository; }

    @Override @Transactional(readOnly = true)
    public PageResponse<SoilReadingDto> getAll(Pageable pageable) {
        return PageResponse.from(repository.findByIsActiveTrue(pageable).map(SoilReadingDto::fromEntity));
    }

    @Override @Transactional(readOnly = true)
    public SoilReadingDto getById(Long id) { return SoilReadingDto.fromEntity(find(id)); }

    @Override @Transactional
    public SoilReadingDto create(SoilReadingDto request) {
        SoilReading e = SoilReading.builder().build(); map(request, e); e.setIsActive(true);
        return SoilReadingDto.fromEntity(repository.save(e));
    }

    @Override @Transactional
    public SoilReadingDto update(Long id, SoilReadingDto request) {
        SoilReading e = find(id); map(request, e); return SoilReadingDto.fromEntity(repository.save(e));
    }

    @Override @Transactional
    public void delete(Long id) { SoilReading e = find(id); e.setIsActive(false); repository.save(e); }

    private SoilReading find(Long id) {
        return repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("SoilReading", "id", id));
    }

    private void map(SoilReadingDto dto, SoilReading entity) {
        if (dto.getFarmId() != null) entity.setFarmId(dto.getFarmId());
        if (dto.getReadingDate() != null) entity.setReadingDate(dto.getReadingDate());
        if (dto.getPhLevel() != null) entity.setPhLevel(dto.getPhLevel());
        if (dto.getNitrogen() != null) entity.setNitrogen(dto.getNitrogen());
        if (dto.getPhosphorus() != null) entity.setPhosphorus(dto.getPhosphorus());
        if (dto.getPotassium() != null) entity.setPotassium(dto.getPotassium());
        if (dto.getMoisture() != null) entity.setMoisture(dto.getMoisture());
        if (dto.getTemperature() != null) entity.setTemperature(dto.getTemperature());
        if (dto.getNotes() != null) entity.setNotes(dto.getNotes());
    }

    @Transactional(readOnly = true)
    public long countActive() {
        return repository.countByIsActiveTrue();
    }

    @Transactional(readOnly = true)
    public java.util.List<SoilReadingDto> listActive() {
        return repository.findByIsActiveTrue().stream()
                .map(SoilReadingDto::fromEntity)
                .collect(java.util.stream.Collectors.toList());
    }

    @Transactional
    public SoilReadingDto activate(Long id) {
        SoilReading entity = find(id);
        entity.setIsActive(true);
        return SoilReadingDto.fromEntity(repository.save(entity));
    }

    @Transactional
    public SoilReadingDto deactivate(Long id) {
        SoilReading entity = find(id);
        entity.setIsActive(false);
        return SoilReadingDto.fromEntity(repository.save(entity));
    }

    @Transactional(readOnly = true)
    public boolean exists(Long id) {
        return repository.existsById(id);
    }

    @Transactional
    public java.util.List<SoilReadingDto> createBulk(java.util.List<SoilReadingDto> requests) {
        java.util.List<SoilReadingDto> results = new java.util.ArrayList<>();
        for (SoilReadingDto req : requests) {
            results.add(create(req));
        }
        return results;
    }

    @Transactional(readOnly = true)
    public org.springframework.data.domain.Page<SoilReadingDto> search(
            String keyword, org.springframework.data.domain.Pageable pageable) {
        // Default: return active page; domain-specific search can override
        return repository.findByIsActiveTrue(pageable).map(SoilReadingDto::fromEntity);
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
    public java.util.List<SoilReadingDto> findRecent(int limit) {
        org.springframework.data.domain.Pageable pageable =
                org.springframework.data.domain.PageRequest.of(0, Math.max(1, Math.min(limit, 100)),
                        org.springframework.data.domain.Sort.by("id").descending());
        return repository.findByIsActiveTrue(pageable).map(SoilReadingDto::fromEntity).getContent();
    }

    @Transactional(readOnly = true)
    public java.util.Optional<SoilReadingDto> findFirstActive() {
        return repository.findByIsActiveTrue().stream().findFirst().map(SoilReadingDto::fromEntity);
    }

    @Transactional
    public int deactivateOlderThan(java.time.LocalDateTime cutoff) {
        int count = 0;
        for (SoilReading entity : repository.findAll()) {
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
    public SoilReadingDto duplicate(Long id) {
        SoilReading source = find(id);
        SoilReading copy = SoilReading.builder().build();
        copy.setIsActive(true);
        // Copy is domain-specific; service create path used for base fields
        return SoilReadingDto.fromEntity(repository.save(copy));
    }

    @Transactional(readOnly = true)
    public java.util.Map<String, Long> countByActiveFlag() {
        java.util.Map<String, Long> map = new java.util.LinkedHashMap<>();
        map.put("active", repository.countByIsActiveTrue());
        map.put("inactive", repository.count() - repository.countByIsActiveTrue());
        return map;
    }

}
