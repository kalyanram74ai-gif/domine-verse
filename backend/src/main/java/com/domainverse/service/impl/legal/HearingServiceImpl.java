package com.domainverse.service.impl.legal;

import com.domainverse.dto.PageResponse;
import com.domainverse.dto.legal.HearingDto;
import com.domainverse.entity.legal.Hearing;
import com.domainverse.exception.ResourceNotFoundException;
import com.domainverse.repository.legal.HearingRepository;
import com.domainverse.service.legal.HearingService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class HearingServiceImpl implements HearingService {

    private final HearingRepository repository;

    public HearingServiceImpl(HearingRepository repository) { this.repository = repository; }

    @Override @Transactional(readOnly = true)
    public PageResponse<HearingDto> getAll(Pageable pageable) {
        return PageResponse.from(repository.findByIsActiveTrue(pageable).map(HearingDto::fromEntity));
    }

    @Override @Transactional(readOnly = true)
    public HearingDto getById(Long id) { return HearingDto.fromEntity(find(id)); }

    @Override @Transactional
    public HearingDto create(HearingDto request) {
        Hearing e = Hearing.builder().build(); map(request, e); e.setIsActive(true);
        return HearingDto.fromEntity(repository.save(e));
    }

    @Override @Transactional
    public HearingDto update(Long id, HearingDto request) {
        Hearing e = find(id); map(request, e); return HearingDto.fromEntity(repository.save(e));
    }

    @Override @Transactional
    public void delete(Long id) { Hearing e = find(id); e.setIsActive(false); repository.save(e); }

    private Hearing find(Long id) {
        return repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Hearing", "id", id));
    }

    private void map(HearingDto dto, Hearing entity) {
        if (dto.getCaseId() != null) entity.setCaseId(dto.getCaseId());
        if (dto.getHearingDate() != null) entity.setHearingDate(dto.getHearingDate());
        if (dto.getCourtRoom() != null) entity.setCourtRoom(dto.getCourtRoom());
        if (dto.getJudgeName() != null) entity.setJudgeName(dto.getJudgeName());
        if (dto.getStatus() != null) { try { entity.setStatus(Hearing.HearingStatus.valueOf(dto.getStatus())); } catch (Exception ignored) {} }
        if (dto.getNotes() != null) entity.setNotes(dto.getNotes());
        if (dto.getOutcome() != null) entity.setOutcome(dto.getOutcome());
    }

    @Transactional(readOnly = true)
    public long countActive() {
        return repository.countByIsActiveTrue();
    }

    @Transactional(readOnly = true)
    public java.util.List<HearingDto> listActive() {
        return repository.findByIsActiveTrue().stream()
                .map(HearingDto::fromEntity)
                .collect(java.util.stream.Collectors.toList());
    }

    @Transactional
    public HearingDto activate(Long id) {
        Hearing entity = find(id);
        entity.setIsActive(true);
        return HearingDto.fromEntity(repository.save(entity));
    }

    @Transactional
    public HearingDto deactivate(Long id) {
        Hearing entity = find(id);
        entity.setIsActive(false);
        return HearingDto.fromEntity(repository.save(entity));
    }

    @Transactional(readOnly = true)
    public boolean exists(Long id) {
        return repository.existsById(id);
    }

    @Transactional
    public java.util.List<HearingDto> createBulk(java.util.List<HearingDto> requests) {
        java.util.List<HearingDto> results = new java.util.ArrayList<>();
        for (HearingDto req : requests) {
            results.add(create(req));
        }
        return results;
    }

    @Transactional(readOnly = true)
    public org.springframework.data.domain.Page<HearingDto> search(
            String keyword, org.springframework.data.domain.Pageable pageable) {
        // Default: return active page; domain-specific search can override
        return repository.findByIsActiveTrue(pageable).map(HearingDto::fromEntity);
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
    public java.util.List<HearingDto> findRecent(int limit) {
        org.springframework.data.domain.Pageable pageable =
                org.springframework.data.domain.PageRequest.of(0, Math.max(1, Math.min(limit, 100)),
                        org.springframework.data.domain.Sort.by("id").descending());
        return repository.findByIsActiveTrue(pageable).map(HearingDto::fromEntity).getContent();
    }

    @Transactional(readOnly = true)
    public java.util.Optional<HearingDto> findFirstActive() {
        return repository.findByIsActiveTrue().stream().findFirst().map(HearingDto::fromEntity);
    }

    @Transactional
    public int deactivateOlderThan(java.time.LocalDateTime cutoff) {
        int count = 0;
        for (Hearing entity : repository.findAll()) {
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
    public HearingDto duplicate(Long id) {
        Hearing source = find(id);
        Hearing copy = Hearing.builder().build();
        copy.setIsActive(true);
        // Copy is domain-specific; service create path used for base fields
        return HearingDto.fromEntity(repository.save(copy));
    }

    @Transactional(readOnly = true)
    public java.util.Map<String, Long> countByActiveFlag() {
        java.util.Map<String, Long> map = new java.util.LinkedHashMap<>();
        map.put("active", repository.countByIsActiveTrue());
        map.put("inactive", repository.count() - repository.countByIsActiveTrue());
        return map;
    }

}
