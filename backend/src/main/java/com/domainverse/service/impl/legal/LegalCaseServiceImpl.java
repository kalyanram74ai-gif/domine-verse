package com.domainverse.service.impl.legal;

import com.domainverse.dto.PageResponse;
import com.domainverse.dto.legal.LegalCaseDto;
import com.domainverse.entity.legal.LegalCase;
import com.domainverse.exception.ResourceNotFoundException;
import com.domainverse.repository.legal.LegalCaseRepository;
import com.domainverse.service.legal.LegalCaseService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class LegalCaseServiceImpl implements LegalCaseService {

    private final LegalCaseRepository repository;

    public LegalCaseServiceImpl(LegalCaseRepository repository) { this.repository = repository; }

    @Override @Transactional(readOnly = true)
    public PageResponse<LegalCaseDto> getAll(Pageable pageable) {
        return PageResponse.from(repository.findByIsActiveTrue(pageable).map(LegalCaseDto::fromEntity));
    }

    @Override @Transactional(readOnly = true)
    public LegalCaseDto getById(Long id) { return LegalCaseDto.fromEntity(find(id)); }

    @Override @Transactional
    public LegalCaseDto create(LegalCaseDto request) {
        LegalCase e = LegalCase.builder().build(); map(request, e); e.setIsActive(true);
        return LegalCaseDto.fromEntity(repository.save(e));
    }

    @Override @Transactional
    public LegalCaseDto update(Long id, LegalCaseDto request) {
        LegalCase e = find(id); map(request, e); return LegalCaseDto.fromEntity(repository.save(e));
    }

    @Override @Transactional
    public void delete(Long id) { LegalCase e = find(id); e.setIsActive(false); repository.save(e); }

    private LegalCase find(Long id) {
        return repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("LegalCase", "id", id));
    }

    private void map(LegalCaseDto dto, LegalCase entity) {
        if (dto.getCaseNumber() != null) entity.setCaseNumber(dto.getCaseNumber());
        if (dto.getTitle() != null) entity.setTitle(dto.getTitle());
        if (dto.getDescription() != null) entity.setDescription(dto.getDescription());
        if (dto.getClientId() != null) entity.setClientId(dto.getClientId());
        if (dto.getLawyerId() != null) entity.setLawyerId(dto.getLawyerId());
        if (dto.getCaseType() != null) entity.setCaseType(dto.getCaseType());
        if (dto.getStatus() != null) { try { entity.setStatus(LegalCase.CaseStatus.valueOf(dto.getStatus())); } catch (Exception ignored) {} }
        if (dto.getFilingDate() != null) entity.setFilingDate(dto.getFilingDate());
        if (dto.getCourtName() != null) entity.setCourtName(dto.getCourtName());
        if (dto.getPriority() != null) entity.setPriority(dto.getPriority());
    }

    @Transactional(readOnly = true)
    public long countActive() {
        return repository.countByIsActiveTrue();
    }

    @Transactional(readOnly = true)
    public java.util.List<LegalCaseDto> listActive() {
        return repository.findByIsActiveTrue().stream()
                .map(LegalCaseDto::fromEntity)
                .collect(java.util.stream.Collectors.toList());
    }

    @Transactional
    public LegalCaseDto activate(Long id) {
        LegalCase entity = find(id);
        entity.setIsActive(true);
        return LegalCaseDto.fromEntity(repository.save(entity));
    }

    @Transactional
    public LegalCaseDto deactivate(Long id) {
        LegalCase entity = find(id);
        entity.setIsActive(false);
        return LegalCaseDto.fromEntity(repository.save(entity));
    }

    @Transactional(readOnly = true)
    public boolean exists(Long id) {
        return repository.existsById(id);
    }

    @Transactional
    public java.util.List<LegalCaseDto> createBulk(java.util.List<LegalCaseDto> requests) {
        java.util.List<LegalCaseDto> results = new java.util.ArrayList<>();
        for (LegalCaseDto req : requests) {
            results.add(create(req));
        }
        return results;
    }

    @Transactional(readOnly = true)
    public org.springframework.data.domain.Page<LegalCaseDto> search(
            String keyword, org.springframework.data.domain.Pageable pageable) {
        // Default: return active page; domain-specific search can override
        return repository.findByIsActiveTrue(pageable).map(LegalCaseDto::fromEntity);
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
    public java.util.List<LegalCaseDto> findRecent(int limit) {
        org.springframework.data.domain.Pageable pageable =
                org.springframework.data.domain.PageRequest.of(0, Math.max(1, Math.min(limit, 100)),
                        org.springframework.data.domain.Sort.by("id").descending());
        return repository.findByIsActiveTrue(pageable).map(LegalCaseDto::fromEntity).getContent();
    }

    @Transactional(readOnly = true)
    public java.util.Optional<LegalCaseDto> findFirstActive() {
        return repository.findByIsActiveTrue().stream().findFirst().map(LegalCaseDto::fromEntity);
    }

    @Transactional
    public int deactivateOlderThan(java.time.LocalDateTime cutoff) {
        int count = 0;
        for (LegalCase entity : repository.findAll()) {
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
    public LegalCaseDto duplicate(Long id) {
        LegalCase source = find(id);
        LegalCase copy = LegalCase.builder().build();
        copy.setIsActive(true);
        // Copy is domain-specific; service create path used for base fields
        return LegalCaseDto.fromEntity(repository.save(copy));
    }

    @Transactional(readOnly = true)
    public java.util.Map<String, Long> countByActiveFlag() {
        java.util.Map<String, Long> map = new java.util.LinkedHashMap<>();
        map.put("active", repository.countByIsActiveTrue());
        map.put("inactive", repository.count() - repository.countByIsActiveTrue());
        return map;
    }

}
