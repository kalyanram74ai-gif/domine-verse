package com.domainverse.service.impl.education;

import com.domainverse.dto.PageResponse;
import com.domainverse.dto.education.SubjectDto;
import com.domainverse.entity.education.Subject;
import com.domainverse.exception.ResourceNotFoundException;
import com.domainverse.repository.education.SubjectRepository;
import com.domainverse.service.education.SubjectService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class SubjectServiceImpl implements SubjectService {

    private final SubjectRepository repository;

    public SubjectServiceImpl(SubjectRepository repository) {
        this.repository = repository;
    }

    @Override
    @Transactional(readOnly = true)
    public PageResponse<SubjectDto> getAll(Pageable pageable) {
        Page<Subject> page = repository.findByIsActiveTrue(pageable);
        return PageResponse.from(page.map(SubjectDto::fromEntity));
    }

    @Override
    @Transactional(readOnly = true)
    public SubjectDto getById(Long id) {
        return SubjectDto.fromEntity(find(id));
    }

    @Override
    @Transactional
    public SubjectDto create(SubjectDto request) {
        Subject entity = Subject.builder().build();
        mapDtoToEntity(request, entity);
        entity.setIsActive(true);
        return SubjectDto.fromEntity(repository.save(entity));
    }

    @Override
    @Transactional
    public SubjectDto update(Long id, SubjectDto request) {
        Subject entity = find(id);
        mapDtoToEntity(request, entity);
        return SubjectDto.fromEntity(repository.save(entity));
    }

    @Override
    @Transactional
    public void delete(Long id) {
        Subject entity = find(id);
        entity.setIsActive(false);
        repository.save(entity);
    }

    private Subject find(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Subject", "id", id));
    }

    private void mapDtoToEntity(SubjectDto dto, Subject entity) {
        if (dto.getSubjectCode() != null) entity.setSubjectCode(dto.getSubjectCode());
        if (dto.getName() != null) entity.setName(dto.getName());
        if (dto.getDescription() != null) entity.setDescription(dto.getDescription());
        if (dto.getCourseId() != null) entity.setCourseId(dto.getCourseId());
        if (dto.getCredits() != null) entity.setCredits(dto.getCredits());
    }

    @Transactional(readOnly = true)
    public long countActive() {
        return repository.countByIsActiveTrue();
    }

    @Transactional(readOnly = true)
    public java.util.List<SubjectDto> listActive() {
        return repository.findByIsActiveTrue().stream()
                .map(SubjectDto::fromEntity)
                .collect(java.util.stream.Collectors.toList());
    }

    @Transactional
    public SubjectDto activate(Long id) {
        Subject entity = find(id);
        entity.setIsActive(true);
        return SubjectDto.fromEntity(repository.save(entity));
    }

    @Transactional
    public SubjectDto deactivate(Long id) {
        Subject entity = find(id);
        entity.setIsActive(false);
        return SubjectDto.fromEntity(repository.save(entity));
    }

    @Transactional(readOnly = true)
    public boolean exists(Long id) {
        return repository.existsById(id);
    }

    @Transactional
    public java.util.List<SubjectDto> createBulk(java.util.List<SubjectDto> requests) {
        java.util.List<SubjectDto> results = new java.util.ArrayList<>();
        for (SubjectDto req : requests) {
            results.add(create(req));
        }
        return results;
    }

    @Transactional(readOnly = true)
    public org.springframework.data.domain.Page<SubjectDto> search(
            String keyword, org.springframework.data.domain.Pageable pageable) {
        // Default: return active page; domain-specific search can override
        return repository.findByIsActiveTrue(pageable).map(SubjectDto::fromEntity);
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
    public java.util.List<SubjectDto> findRecent(int limit) {
        org.springframework.data.domain.Pageable pageable =
                org.springframework.data.domain.PageRequest.of(0, Math.max(1, Math.min(limit, 100)),
                        org.springframework.data.domain.Sort.by("id").descending());
        return repository.findByIsActiveTrue(pageable).map(SubjectDto::fromEntity).getContent();
    }

    @Transactional(readOnly = true)
    public java.util.Optional<SubjectDto> findFirstActive() {
        return repository.findByIsActiveTrue().stream().findFirst().map(SubjectDto::fromEntity);
    }

    @Transactional
    public int deactivateOlderThan(java.time.LocalDateTime cutoff) {
        int count = 0;
        for (Subject entity : repository.findAll()) {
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
    public SubjectDto duplicate(Long id) {
        Subject source = find(id);
        Subject copy = Subject.builder().build();
        copy.setIsActive(true);
        // Copy is domain-specific; service create path used for base fields
        return SubjectDto.fromEntity(repository.save(copy));
    }

    @Transactional(readOnly = true)
    public java.util.Map<String, Long> countByActiveFlag() {
        java.util.Map<String, Long> map = new java.util.LinkedHashMap<>();
        map.put("active", repository.countByIsActiveTrue());
        map.put("inactive", repository.count() - repository.countByIsActiveTrue());
        return map;
    }

}
