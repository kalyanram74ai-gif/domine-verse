package com.domainverse.service.impl.education;

import com.domainverse.dto.PageResponse;
import com.domainverse.dto.education.ExamDto;
import com.domainverse.entity.education.Exam;
import com.domainverse.exception.ResourceNotFoundException;
import com.domainverse.repository.education.ExamRepository;
import com.domainverse.service.education.ExamService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ExamServiceImpl implements ExamService {

    private final ExamRepository repository;

    public ExamServiceImpl(ExamRepository repository) {
        this.repository = repository;
    }

    @Override
    @Transactional(readOnly = true)
    public PageResponse<ExamDto> getAll(Pageable pageable) {
        Page<Exam> page = repository.findByIsActiveTrue(pageable);
        return PageResponse.from(page.map(ExamDto::fromEntity));
    }

    @Override
    @Transactional(readOnly = true)
    public ExamDto getById(Long id) {
        return ExamDto.fromEntity(find(id));
    }

    @Override
    @Transactional
    public ExamDto create(ExamDto request) {
        Exam entity = Exam.builder().build();
        mapDtoToEntity(request, entity);
        entity.setIsActive(true);
        return ExamDto.fromEntity(repository.save(entity));
    }

    @Override
    @Transactional
    public ExamDto update(Long id, ExamDto request) {
        Exam entity = find(id);
        mapDtoToEntity(request, entity);
        return ExamDto.fromEntity(repository.save(entity));
    }

    @Override
    @Transactional
    public void delete(Long id) {
        Exam entity = find(id);
        entity.setIsActive(false);
        repository.save(entity);
    }

    private Exam find(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Exam", "id", id));
    }

    private void mapDtoToEntity(ExamDto dto, Exam entity) {
        if (dto.getExamCode() != null) entity.setExamCode(dto.getExamCode());
        if (dto.getName() != null) entity.setName(dto.getName());
        if (dto.getCourseId() != null) entity.setCourseId(dto.getCourseId());
        if (dto.getExamDate() != null) entity.setExamDate(dto.getExamDate());
        if (dto.getStartTime() != null) entity.setStartTime(dto.getStartTime());
        if (dto.getDurationMinutes() != null) entity.setDurationMinutes(dto.getDurationMinutes());
        if (dto.getTotalMarks() != null) entity.setTotalMarks(dto.getTotalMarks());
        if (dto.getExamType() != null) entity.setExamType(dto.getExamType());
        if (dto.getStatus() != null) {
            try { entity.setStatus(Exam.ExamStatus.valueOf(dto.getStatus())); } catch (Exception ignored) {}
        }
    }

    @Transactional(readOnly = true)
    public long countActive() {
        return repository.countByIsActiveTrue();
    }

    @Transactional(readOnly = true)
    public java.util.List<ExamDto> listActive() {
        return repository.findByIsActiveTrue().stream()
                .map(ExamDto::fromEntity)
                .collect(java.util.stream.Collectors.toList());
    }

    @Transactional
    public ExamDto activate(Long id) {
        Exam entity = find(id);
        entity.setIsActive(true);
        return ExamDto.fromEntity(repository.save(entity));
    }

    @Transactional
    public ExamDto deactivate(Long id) {
        Exam entity = find(id);
        entity.setIsActive(false);
        return ExamDto.fromEntity(repository.save(entity));
    }

    @Transactional(readOnly = true)
    public boolean exists(Long id) {
        return repository.existsById(id);
    }

    @Transactional
    public java.util.List<ExamDto> createBulk(java.util.List<ExamDto> requests) {
        java.util.List<ExamDto> results = new java.util.ArrayList<>();
        for (ExamDto req : requests) {
            results.add(create(req));
        }
        return results;
    }

    @Transactional(readOnly = true)
    public org.springframework.data.domain.Page<ExamDto> search(
            String keyword, org.springframework.data.domain.Pageable pageable) {
        // Default: return active page; domain-specific search can override
        return repository.findByIsActiveTrue(pageable).map(ExamDto::fromEntity);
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
    public java.util.List<ExamDto> findRecent(int limit) {
        org.springframework.data.domain.Pageable pageable =
                org.springframework.data.domain.PageRequest.of(0, Math.max(1, Math.min(limit, 100)),
                        org.springframework.data.domain.Sort.by("id").descending());
        return repository.findByIsActiveTrue(pageable).map(ExamDto::fromEntity).getContent();
    }

    @Transactional(readOnly = true)
    public java.util.Optional<ExamDto> findFirstActive() {
        return repository.findByIsActiveTrue().stream().findFirst().map(ExamDto::fromEntity);
    }

    @Transactional
    public int deactivateOlderThan(java.time.LocalDateTime cutoff) {
        int count = 0;
        for (Exam entity : repository.findAll()) {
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
    public ExamDto duplicate(Long id) {
        Exam source = find(id);
        Exam copy = Exam.builder().build();
        copy.setIsActive(true);
        // Copy is domain-specific; service create path used for base fields
        return ExamDto.fromEntity(repository.save(copy));
    }

    @Transactional(readOnly = true)
    public java.util.Map<String, Long> countByActiveFlag() {
        java.util.Map<String, Long> map = new java.util.LinkedHashMap<>();
        map.put("active", repository.countByIsActiveTrue());
        map.put("inactive", repository.count() - repository.countByIsActiveTrue());
        return map;
    }

}
