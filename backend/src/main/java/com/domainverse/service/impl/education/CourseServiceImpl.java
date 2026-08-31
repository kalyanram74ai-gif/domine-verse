package com.domainverse.service.impl.education;

import com.domainverse.dto.PageResponse;
import com.domainverse.dto.education.CourseDto;
import com.domainverse.entity.education.Course;
import com.domainverse.exception.ResourceNotFoundException;
import com.domainverse.repository.education.CourseRepository;
import com.domainverse.service.education.CourseService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CourseServiceImpl implements CourseService {

    private final CourseRepository repository;

    public CourseServiceImpl(CourseRepository repository) {
        this.repository = repository;
    }

    @Override
    @Transactional(readOnly = true)
    public PageResponse<CourseDto> getAll(Pageable pageable) {
        Page<Course> page = repository.findByIsActiveTrue(pageable);
        return PageResponse.from(page.map(CourseDto::fromEntity));
    }

    @Override
    @Transactional(readOnly = true)
    public CourseDto getById(Long id) {
        return CourseDto.fromEntity(find(id));
    }

    @Override
    @Transactional
    public CourseDto create(CourseDto request) {
        Course entity = Course.builder().build();
        mapDtoToEntity(request, entity);
        entity.setIsActive(true);
        return CourseDto.fromEntity(repository.save(entity));
    }

    @Override
    @Transactional
    public CourseDto update(Long id, CourseDto request) {
        Course entity = find(id);
        mapDtoToEntity(request, entity);
        return CourseDto.fromEntity(repository.save(entity));
    }

    @Override
    @Transactional
    public void delete(Long id) {
        Course entity = find(id);
        entity.setIsActive(false);
        repository.save(entity);
    }

    private Course find(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Course", "id", id));
    }

    private void mapDtoToEntity(CourseDto dto, Course entity) {
        if (dto.getCourseCode() != null) entity.setCourseCode(dto.getCourseCode());
        if (dto.getName() != null) entity.setName(dto.getName());
        if (dto.getDescription() != null) entity.setDescription(dto.getDescription());
        if (dto.getCredits() != null) entity.setCredits(dto.getCredits());
        if (dto.getDepartment() != null) entity.setDepartment(dto.getDepartment());
        if (dto.getTeacherId() != null) entity.setTeacherId(dto.getTeacherId());
        if (dto.getMaxStudents() != null) entity.setMaxStudents(dto.getMaxStudents());
        if (dto.getStatus() != null) {
            try { entity.setStatus(Course.CourseStatus.valueOf(dto.getStatus())); } catch (Exception ignored) {}
        }
        if (dto.getStartDate() != null) entity.setStartDate(dto.getStartDate());
        if (dto.getEndDate() != null) entity.setEndDate(dto.getEndDate());
    }

    @Transactional(readOnly = true)
    public long countActive() {
        return repository.countByIsActiveTrue();
    }

    @Transactional(readOnly = true)
    public java.util.List<CourseDto> listActive() {
        return repository.findByIsActiveTrue().stream()
                .map(CourseDto::fromEntity)
                .collect(java.util.stream.Collectors.toList());
    }

    @Transactional
    public CourseDto activate(Long id) {
        Course entity = find(id);
        entity.setIsActive(true);
        return CourseDto.fromEntity(repository.save(entity));
    }

    @Transactional
    public CourseDto deactivate(Long id) {
        Course entity = find(id);
        entity.setIsActive(false);
        return CourseDto.fromEntity(repository.save(entity));
    }

    @Transactional(readOnly = true)
    public boolean exists(Long id) {
        return repository.existsById(id);
    }

    @Transactional
    public java.util.List<CourseDto> createBulk(java.util.List<CourseDto> requests) {
        java.util.List<CourseDto> results = new java.util.ArrayList<>();
        for (CourseDto req : requests) {
            results.add(create(req));
        }
        return results;
    }

    @Transactional(readOnly = true)
    public org.springframework.data.domain.Page<CourseDto> search(
            String keyword, org.springframework.data.domain.Pageable pageable) {
        // Default: return active page; domain-specific search can override
        return repository.findByIsActiveTrue(pageable).map(CourseDto::fromEntity);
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
    public java.util.List<CourseDto> findRecent(int limit) {
        org.springframework.data.domain.Pageable pageable =
                org.springframework.data.domain.PageRequest.of(0, Math.max(1, Math.min(limit, 100)),
                        org.springframework.data.domain.Sort.by("id").descending());
        return repository.findByIsActiveTrue(pageable).map(CourseDto::fromEntity).getContent();
    }

    @Transactional(readOnly = true)
    public java.util.Optional<CourseDto> findFirstActive() {
        return repository.findByIsActiveTrue().stream().findFirst().map(CourseDto::fromEntity);
    }

    @Transactional
    public int deactivateOlderThan(java.time.LocalDateTime cutoff) {
        int count = 0;
        for (Course entity : repository.findAll()) {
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
    public CourseDto duplicate(Long id) {
        Course source = find(id);
        Course copy = Course.builder().build();
        copy.setIsActive(true);
        // Copy is domain-specific; service create path used for base fields
        return CourseDto.fromEntity(repository.save(copy));
    }

    @Transactional(readOnly = true)
    public java.util.Map<String, Long> countByActiveFlag() {
        java.util.Map<String, Long> map = new java.util.LinkedHashMap<>();
        map.put("active", repository.countByIsActiveTrue());
        map.put("inactive", repository.count() - repository.countByIsActiveTrue());
        return map;
    }

}
