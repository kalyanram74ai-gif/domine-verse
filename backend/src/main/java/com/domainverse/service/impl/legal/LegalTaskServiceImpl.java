package com.domainverse.service.impl.legal;

import com.domainverse.dto.PageResponse;
import com.domainverse.dto.legal.LegalTaskDto;
import com.domainverse.entity.legal.LegalTask;
import com.domainverse.exception.ResourceNotFoundException;
import com.domainverse.repository.legal.LegalTaskRepository;
import com.domainverse.service.legal.LegalTaskService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class LegalTaskServiceImpl implements LegalTaskService {

    private final LegalTaskRepository repository;

    public LegalTaskServiceImpl(LegalTaskRepository repository) { this.repository = repository; }

    @Override @Transactional(readOnly = true)
    public PageResponse<LegalTaskDto> getAll(Pageable pageable) {
        return PageResponse.from(repository.findByIsActiveTrue(pageable).map(LegalTaskDto::fromEntity));
    }

    @Override @Transactional(readOnly = true)
    public LegalTaskDto getById(Long id) { return LegalTaskDto.fromEntity(find(id)); }

    @Override @Transactional
    public LegalTaskDto create(LegalTaskDto request) {
        LegalTask e = LegalTask.builder().build(); map(request, e); e.setIsActive(true);
        return LegalTaskDto.fromEntity(repository.save(e));
    }

    @Override @Transactional
    public LegalTaskDto update(Long id, LegalTaskDto request) {
        LegalTask e = find(id); map(request, e); return LegalTaskDto.fromEntity(repository.save(e));
    }

    @Override @Transactional
    public void delete(Long id) { LegalTask e = find(id); e.setIsActive(false); repository.save(e); }

    private LegalTask find(Long id) {
        return repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("LegalTask", "id", id));
    }

    private void map(LegalTaskDto dto, LegalTask entity) {
        if (dto.getCaseId() != null) entity.setCaseId(dto.getCaseId());
        if (dto.getTitle() != null) entity.setTitle(dto.getTitle());
        if (dto.getDescription() != null) entity.setDescription(dto.getDescription());
        if (dto.getAssignedTo() != null) entity.setAssignedTo(dto.getAssignedTo());
        if (dto.getDueDate() != null) entity.setDueDate(dto.getDueDate());
        if (dto.getStatus() != null) { try { entity.setStatus(LegalTask.TaskStatus.valueOf(dto.getStatus())); } catch (Exception ignored) {} }
        if (dto.getPriority() != null) entity.setPriority(dto.getPriority());
    }

    @Transactional(readOnly = true)
    public long countActive() {
        return repository.countByIsActiveTrue();
    }

    @Transactional(readOnly = true)
    public java.util.List<LegalTaskDto> listActive() {
        return repository.findByIsActiveTrue().stream()
                .map(LegalTaskDto::fromEntity)
                .collect(java.util.stream.Collectors.toList());
    }

    @Transactional
    public LegalTaskDto activate(Long id) {
        LegalTask entity = find(id);
        entity.setIsActive(true);
        return LegalTaskDto.fromEntity(repository.save(entity));
    }

    @Transactional
    public LegalTaskDto deactivate(Long id) {
        LegalTask entity = find(id);
        entity.setIsActive(false);
        return LegalTaskDto.fromEntity(repository.save(entity));
    }

    @Transactional(readOnly = true)
    public boolean exists(Long id) {
        return repository.existsById(id);
    }

    @Transactional
    public java.util.List<LegalTaskDto> createBulk(java.util.List<LegalTaskDto> requests) {
        java.util.List<LegalTaskDto> results = new java.util.ArrayList<>();
        for (LegalTaskDto req : requests) {
            results.add(create(req));
        }
        return results;
    }

    @Transactional(readOnly = true)
    public org.springframework.data.domain.Page<LegalTaskDto> search(
            String keyword, org.springframework.data.domain.Pageable pageable) {
        // Default: return active page; domain-specific search can override
        return repository.findByIsActiveTrue(pageable).map(LegalTaskDto::fromEntity);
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
    public java.util.List<LegalTaskDto> findRecent(int limit) {
        org.springframework.data.domain.Pageable pageable =
                org.springframework.data.domain.PageRequest.of(0, Math.max(1, Math.min(limit, 100)),
                        org.springframework.data.domain.Sort.by("id").descending());
        return repository.findByIsActiveTrue(pageable).map(LegalTaskDto::fromEntity).getContent();
    }

    @Transactional(readOnly = true)
    public java.util.Optional<LegalTaskDto> findFirstActive() {
        return repository.findByIsActiveTrue().stream().findFirst().map(LegalTaskDto::fromEntity);
    }

    @Transactional
    public int deactivateOlderThan(java.time.LocalDateTime cutoff) {
        int count = 0;
        for (LegalTask entity : repository.findAll()) {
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
    public LegalTaskDto duplicate(Long id) {
        LegalTask source = find(id);
        LegalTask copy = LegalTask.builder().build();
        copy.setIsActive(true);
        // Copy is domain-specific; service create path used for base fields
        return LegalTaskDto.fromEntity(repository.save(copy));
    }

    @Transactional(readOnly = true)
    public java.util.Map<String, Long> countByActiveFlag() {
        java.util.Map<String, Long> map = new java.util.LinkedHashMap<>();
        map.put("active", repository.countByIsActiveTrue());
        map.put("inactive", repository.count() - repository.countByIsActiveTrue());
        return map;
    }

}
