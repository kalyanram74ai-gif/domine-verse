package com.domainverse.service.impl.education;

import com.domainverse.dto.PageResponse;
import com.domainverse.dto.education.AssignmentDto;
import com.domainverse.entity.education.Assignment;
import com.domainverse.exception.ResourceNotFoundException;
import com.domainverse.repository.education.AssignmentRepository;
import com.domainverse.service.education.AssignmentService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AssignmentServiceImpl implements AssignmentService {

    private final AssignmentRepository repository;

    public AssignmentServiceImpl(AssignmentRepository repository) {
        this.repository = repository;
    }

    @Override
    @Transactional(readOnly = true)
    public PageResponse<AssignmentDto> getAll(Pageable pageable) {
        Page<Assignment> page = repository.findByIsActiveTrue(pageable);
        return PageResponse.from(page.map(AssignmentDto::fromEntity));
    }

    @Override
    @Transactional(readOnly = true)
    public AssignmentDto getById(Long id) {
        return AssignmentDto.fromEntity(find(id));
    }

    @Override
    @Transactional
    public AssignmentDto create(AssignmentDto request) {
        Assignment entity = Assignment.builder().build();
        mapDtoToEntity(request, entity);
        entity.setIsActive(true);
        return AssignmentDto.fromEntity(repository.save(entity));
    }

    @Override
    @Transactional
    public AssignmentDto update(Long id, AssignmentDto request) {
        Assignment entity = find(id);
        mapDtoToEntity(request, entity);
        return AssignmentDto.fromEntity(repository.save(entity));
    }

    @Override
    @Transactional
    public void delete(Long id) {
        Assignment entity = find(id);
        entity.setIsActive(false);
        repository.save(entity);
    }

    private Assignment find(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Assignment", "id", id));
    }

    private void mapDtoToEntity(AssignmentDto dto, Assignment entity) {
        if (dto.getAssignmentCode() != null) entity.setAssignmentCode(dto.getAssignmentCode());
        if (dto.getTitle() != null) entity.setTitle(dto.getTitle());
        if (dto.getDescription() != null) entity.setDescription(dto.getDescription());
        if (dto.getCourseId() != null) entity.setCourseId(dto.getCourseId());
        if (dto.getTeacherId() != null) entity.setTeacherId(dto.getTeacherId());
        if (dto.getDueDate() != null) entity.setDueDate(dto.getDueDate());
        if (dto.getMaxMarks() != null) entity.setMaxMarks(dto.getMaxMarks());
        if (dto.getStatus() != null) {
            try { entity.setStatus(Assignment.AssignmentStatus.valueOf(dto.getStatus())); } catch (Exception ignored) {}
        }
    }

    @Transactional(readOnly = true)
    public long countActive() {
        return repository.countByIsActiveTrue();
    }

    @Transactional(readOnly = true)
    public java.util.List<AssignmentDto> listActive() {
        return repository.findByIsActiveTrue().stream()
                .map(AssignmentDto::fromEntity)
                .collect(java.util.stream.Collectors.toList());
    }

    @Transactional
    public AssignmentDto activate(Long id) {
        Assignment entity = find(id);
        entity.setIsActive(true);
        return AssignmentDto.fromEntity(repository.save(entity));
    }

    @Transactional
    public AssignmentDto deactivate(Long id) {
        Assignment entity = find(id);
        entity.setIsActive(false);
        return AssignmentDto.fromEntity(repository.save(entity));
    }

    @Transactional(readOnly = true)
    public boolean exists(Long id) {
        return repository.existsById(id);
    }

    @Transactional
    public java.util.List<AssignmentDto> createBulk(java.util.List<AssignmentDto> requests) {
        java.util.List<AssignmentDto> results = new java.util.ArrayList<>();
        for (AssignmentDto req : requests) {
            results.add(create(req));
        }
        return results;
    }

    @Transactional(readOnly = true)
    public org.springframework.data.domain.Page<AssignmentDto> search(
            String keyword, org.springframework.data.domain.Pageable pageable) {
        // Default: return active page; domain-specific search can override
        return repository.findByIsActiveTrue(pageable).map(AssignmentDto::fromEntity);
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
    public java.util.List<AssignmentDto> findRecent(int limit) {
        org.springframework.data.domain.Pageable pageable =
                org.springframework.data.domain.PageRequest.of(0, Math.max(1, Math.min(limit, 100)),
                        org.springframework.data.domain.Sort.by("id").descending());
        return repository.findByIsActiveTrue(pageable).map(AssignmentDto::fromEntity).getContent();
    }

    @Transactional(readOnly = true)
    public java.util.Optional<AssignmentDto> findFirstActive() {
        return repository.findByIsActiveTrue().stream().findFirst().map(AssignmentDto::fromEntity);
    }

    @Transactional
    public int deactivateOlderThan(java.time.LocalDateTime cutoff) {
        int count = 0;
        for (Assignment entity : repository.findAll()) {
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
    public AssignmentDto duplicate(Long id) {
        Assignment source = find(id);
        Assignment copy = Assignment.builder().build();
        copy.setIsActive(true);
        // Copy is domain-specific; service create path used for base fields
        return AssignmentDto.fromEntity(repository.save(copy));
    }

    @Transactional(readOnly = true)
    public java.util.Map<String, Long> countByActiveFlag() {
        java.util.Map<String, Long> map = new java.util.LinkedHashMap<>();
        map.put("active", repository.countByIsActiveTrue());
        map.put("inactive", repository.count() - repository.countByIsActiveTrue());
        return map;
    }

}
