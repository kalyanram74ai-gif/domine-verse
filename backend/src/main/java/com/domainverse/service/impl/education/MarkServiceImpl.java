package com.domainverse.service.impl.education;

import com.domainverse.dto.PageResponse;
import com.domainverse.dto.education.MarkDto;
import com.domainverse.entity.education.Mark;
import com.domainverse.exception.ResourceNotFoundException;
import com.domainverse.repository.education.MarkRepository;
import com.domainverse.service.education.MarkService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class MarkServiceImpl implements MarkService {

    private final MarkRepository repository;

    public MarkServiceImpl(MarkRepository repository) {
        this.repository = repository;
    }

    @Override
    @Transactional(readOnly = true)
    public PageResponse<MarkDto> getAll(Pageable pageable) {
        Page<Mark> page = repository.findByIsActiveTrue(pageable);
        return PageResponse.from(page.map(MarkDto::fromEntity));
    }

    @Override
    @Transactional(readOnly = true)
    public MarkDto getById(Long id) {
        return MarkDto.fromEntity(find(id));
    }

    @Override
    @Transactional
    public MarkDto create(MarkDto request) {
        Mark entity = Mark.builder().build();
        mapDtoToEntity(request, entity);
        entity.setIsActive(true);
        return MarkDto.fromEntity(repository.save(entity));
    }

    @Override
    @Transactional
    public MarkDto update(Long id, MarkDto request) {
        Mark entity = find(id);
        mapDtoToEntity(request, entity);
        return MarkDto.fromEntity(repository.save(entity));
    }

    @Override
    @Transactional
    public void delete(Long id) {
        Mark entity = find(id);
        entity.setIsActive(false);
        repository.save(entity);
    }

    private Mark find(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Mark", "id", id));
    }

    private void mapDtoToEntity(MarkDto dto, Mark entity) {
        if (dto.getStudentId() != null) entity.setStudentId(dto.getStudentId());
        if (dto.getExamId() != null) entity.setExamId(dto.getExamId());
        if (dto.getCourseId() != null) entity.setCourseId(dto.getCourseId());
        if (dto.getMarksObtained() != null) entity.setMarksObtained(dto.getMarksObtained());
        if (dto.getTotalMarks() != null) entity.setTotalMarks(dto.getTotalMarks());
        if (dto.getGrade() != null) entity.setGrade(dto.getGrade());
        if (dto.getRemarks() != null) entity.setRemarks(dto.getRemarks());
    }

    @Transactional(readOnly = true)
    public long countActive() {
        return repository.countByIsActiveTrue();
    }

    @Transactional(readOnly = true)
    public java.util.List<MarkDto> listActive() {
        return repository.findByIsActiveTrue().stream()
                .map(MarkDto::fromEntity)
                .collect(java.util.stream.Collectors.toList());
    }

    @Transactional
    public MarkDto activate(Long id) {
        Mark entity = find(id);
        entity.setIsActive(true);
        return MarkDto.fromEntity(repository.save(entity));
    }

    @Transactional
    public MarkDto deactivate(Long id) {
        Mark entity = find(id);
        entity.setIsActive(false);
        return MarkDto.fromEntity(repository.save(entity));
    }

    @Transactional(readOnly = true)
    public boolean exists(Long id) {
        return repository.existsById(id);
    }

    @Transactional
    public java.util.List<MarkDto> createBulk(java.util.List<MarkDto> requests) {
        java.util.List<MarkDto> results = new java.util.ArrayList<>();
        for (MarkDto req : requests) {
            results.add(create(req));
        }
        return results;
    }

    @Transactional(readOnly = true)
    public org.springframework.data.domain.Page<MarkDto> search(
            String keyword, org.springframework.data.domain.Pageable pageable) {
        // Default: return active page; domain-specific search can override
        return repository.findByIsActiveTrue(pageable).map(MarkDto::fromEntity);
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
    public java.util.List<MarkDto> findRecent(int limit) {
        org.springframework.data.domain.Pageable pageable =
                org.springframework.data.domain.PageRequest.of(0, Math.max(1, Math.min(limit, 100)),
                        org.springframework.data.domain.Sort.by("id").descending());
        return repository.findByIsActiveTrue(pageable).map(MarkDto::fromEntity).getContent();
    }

    @Transactional(readOnly = true)
    public java.util.Optional<MarkDto> findFirstActive() {
        return repository.findByIsActiveTrue().stream().findFirst().map(MarkDto::fromEntity);
    }

    @Transactional
    public int deactivateOlderThan(java.time.LocalDateTime cutoff) {
        int count = 0;
        for (Mark entity : repository.findAll()) {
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
    public MarkDto duplicate(Long id) {
        Mark source = find(id);
        Mark copy = Mark.builder().build();
        copy.setIsActive(true);
        // Copy is domain-specific; service create path used for base fields
        return MarkDto.fromEntity(repository.save(copy));
    }

    @Transactional(readOnly = true)
    public java.util.Map<String, Long> countByActiveFlag() {
        java.util.Map<String, Long> map = new java.util.LinkedHashMap<>();
        map.put("active", repository.countByIsActiveTrue());
        map.put("inactive", repository.count() - repository.countByIsActiveTrue());
        return map;
    }

}
