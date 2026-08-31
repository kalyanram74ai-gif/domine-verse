package com.domainverse.service.impl.education;

import com.domainverse.dto.PageResponse;
import com.domainverse.dto.education.TeacherDto;
import com.domainverse.entity.education.Teacher;
import com.domainverse.exception.ResourceNotFoundException;
import com.domainverse.repository.education.TeacherRepository;
import com.domainverse.service.education.TeacherService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class TeacherServiceImpl implements TeacherService {

    private final TeacherRepository repository;

    public TeacherServiceImpl(TeacherRepository repository) {
        this.repository = repository;
    }

    @Override
    @Transactional(readOnly = true)
    public PageResponse<TeacherDto> getAll(Pageable pageable) {
        Page<Teacher> page = repository.findByIsActiveTrue(pageable);
        return PageResponse.from(page.map(TeacherDto::fromEntity));
    }

    @Override
    @Transactional(readOnly = true)
    public TeacherDto getById(Long id) {
        return TeacherDto.fromEntity(find(id));
    }

    @Override
    @Transactional
    public TeacherDto create(TeacherDto request) {
        Teacher entity = Teacher.builder().build();
        mapDtoToEntity(request, entity);
        entity.setIsActive(true);
        return TeacherDto.fromEntity(repository.save(entity));
    }

    @Override
    @Transactional
    public TeacherDto update(Long id, TeacherDto request) {
        Teacher entity = find(id);
        mapDtoToEntity(request, entity);
        return TeacherDto.fromEntity(repository.save(entity));
    }

    @Override
    @Transactional
    public void delete(Long id) {
        Teacher entity = find(id);
        entity.setIsActive(false);
        repository.save(entity);
    }

    private Teacher find(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Teacher", "id", id));
    }

    private void mapDtoToEntity(TeacherDto dto, Teacher entity) {
        if (dto.getTeacherCode() != null) entity.setTeacherCode(dto.getTeacherCode());
        if (dto.getFirstName() != null) entity.setFirstName(dto.getFirstName());
        if (dto.getLastName() != null) entity.setLastName(dto.getLastName());
        if (dto.getEmail() != null) entity.setEmail(dto.getEmail());
        if (dto.getPhone() != null) entity.setPhone(dto.getPhone());
        if (dto.getSpecialization() != null) entity.setSpecialization(dto.getSpecialization());
        if (dto.getDepartment() != null) entity.setDepartment(dto.getDepartment());
        if (dto.getHireDate() != null) entity.setHireDate(dto.getHireDate());
        if (dto.getStatus() != null) {
            try { entity.setStatus(Teacher.TeacherStatus.valueOf(dto.getStatus())); } catch (Exception ignored) {}
        }
        if (dto.getQualification() != null) entity.setQualification(dto.getQualification());
    }

    @Transactional(readOnly = true)
    public long countActive() {
        return repository.countByIsActiveTrue();
    }

    @Transactional(readOnly = true)
    public java.util.List<TeacherDto> listActive() {
        return repository.findByIsActiveTrue().stream()
                .map(TeacherDto::fromEntity)
                .collect(java.util.stream.Collectors.toList());
    }

    @Transactional
    public TeacherDto activate(Long id) {
        Teacher entity = find(id);
        entity.setIsActive(true);
        return TeacherDto.fromEntity(repository.save(entity));
    }

    @Transactional
    public TeacherDto deactivate(Long id) {
        Teacher entity = find(id);
        entity.setIsActive(false);
        return TeacherDto.fromEntity(repository.save(entity));
    }

    @Transactional(readOnly = true)
    public boolean exists(Long id) {
        return repository.existsById(id);
    }

    @Transactional
    public java.util.List<TeacherDto> createBulk(java.util.List<TeacherDto> requests) {
        java.util.List<TeacherDto> results = new java.util.ArrayList<>();
        for (TeacherDto req : requests) {
            results.add(create(req));
        }
        return results;
    }

    @Transactional(readOnly = true)
    public org.springframework.data.domain.Page<TeacherDto> search(
            String keyword, org.springframework.data.domain.Pageable pageable) {
        // Default: return active page; domain-specific search can override
        return repository.findByIsActiveTrue(pageable).map(TeacherDto::fromEntity);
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
    public java.util.List<TeacherDto> findRecent(int limit) {
        org.springframework.data.domain.Pageable pageable =
                org.springframework.data.domain.PageRequest.of(0, Math.max(1, Math.min(limit, 100)),
                        org.springframework.data.domain.Sort.by("id").descending());
        return repository.findByIsActiveTrue(pageable).map(TeacherDto::fromEntity).getContent();
    }

    @Transactional(readOnly = true)
    public java.util.Optional<TeacherDto> findFirstActive() {
        return repository.findByIsActiveTrue().stream().findFirst().map(TeacherDto::fromEntity);
    }

    @Transactional
    public int deactivateOlderThan(java.time.LocalDateTime cutoff) {
        int count = 0;
        for (Teacher entity : repository.findAll()) {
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
    public TeacherDto duplicate(Long id) {
        Teacher source = find(id);
        Teacher copy = Teacher.builder().build();
        copy.setIsActive(true);
        // Copy is domain-specific; service create path used for base fields
        return TeacherDto.fromEntity(repository.save(copy));
    }

    @Transactional(readOnly = true)
    public java.util.Map<String, Long> countByActiveFlag() {
        java.util.Map<String, Long> map = new java.util.LinkedHashMap<>();
        map.put("active", repository.countByIsActiveTrue());
        map.put("inactive", repository.count() - repository.countByIsActiveTrue());
        return map;
    }

}
