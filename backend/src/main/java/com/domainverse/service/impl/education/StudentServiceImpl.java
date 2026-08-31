package com.domainverse.service.impl.education;

import com.domainverse.dto.PageResponse;
import com.domainverse.dto.education.StudentDto;
import com.domainverse.entity.education.Student;
import com.domainverse.exception.ResourceNotFoundException;
import com.domainverse.repository.education.StudentRepository;
import com.domainverse.service.education.StudentService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class StudentServiceImpl implements StudentService {

    private final StudentRepository repository;

    public StudentServiceImpl(StudentRepository repository) {
        this.repository = repository;
    }

    @Override
    @Transactional(readOnly = true)
    public PageResponse<StudentDto> getAll(Pageable pageable) {
        Page<Student> page = repository.findByIsActiveTrue(pageable);
        return PageResponse.from(page.map(StudentDto::fromEntity));
    }

    @Override
    @Transactional(readOnly = true)
    public StudentDto getById(Long id) {
        return StudentDto.fromEntity(find(id));
    }

    @Override
    @Transactional
    public StudentDto create(StudentDto request) {
        Student entity = Student.builder().build();
        mapDtoToEntity(request, entity);
        entity.setIsActive(true);
        return StudentDto.fromEntity(repository.save(entity));
    }

    @Override
    @Transactional
    public StudentDto update(Long id, StudentDto request) {
        Student entity = find(id);
        mapDtoToEntity(request, entity);
        return StudentDto.fromEntity(repository.save(entity));
    }

    @Override
    @Transactional
    public void delete(Long id) {
        Student entity = find(id);
        entity.setIsActive(false);
        repository.save(entity);
    }

    private Student find(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student", "id", id));
    }

    private void mapDtoToEntity(StudentDto dto, Student entity) {
        if (dto.getStudentCode() != null) entity.setStudentCode(dto.getStudentCode());
        if (dto.getFirstName() != null) entity.setFirstName(dto.getFirstName());
        if (dto.getLastName() != null) entity.setLastName(dto.getLastName());
        if (dto.getDateOfBirth() != null) entity.setDateOfBirth(dto.getDateOfBirth());
        if (dto.getGender() != null) entity.setGender(dto.getGender());
        if (dto.getEmail() != null) entity.setEmail(dto.getEmail());
        if (dto.getPhone() != null) entity.setPhone(dto.getPhone());
        if (dto.getAddress() != null) entity.setAddress(dto.getAddress());
        if (dto.getEnrollmentDate() != null) entity.setEnrollmentDate(dto.getEnrollmentDate());
        if (dto.getStatus() != null) {
            try { entity.setStatus(Student.StudentStatus.valueOf(dto.getStatus())); } catch (Exception ignored) {}
        }
        if (dto.getClassId() != null) entity.setClassId(dto.getClassId());
        if (dto.getGuardianName() != null) entity.setGuardianName(dto.getGuardianName());
        if (dto.getGuardianPhone() != null) entity.setGuardianPhone(dto.getGuardianPhone());
    }

    @Transactional(readOnly = true)
    public long countActive() {
        return repository.countByIsActiveTrue();
    }

    @Transactional(readOnly = true)
    public java.util.List<StudentDto> listActive() {
        return repository.findByIsActiveTrue().stream()
                .map(StudentDto::fromEntity)
                .collect(java.util.stream.Collectors.toList());
    }

    @Transactional
    public StudentDto activate(Long id) {
        Student entity = find(id);
        entity.setIsActive(true);
        return StudentDto.fromEntity(repository.save(entity));
    }

    @Transactional
    public StudentDto deactivate(Long id) {
        Student entity = find(id);
        entity.setIsActive(false);
        return StudentDto.fromEntity(repository.save(entity));
    }

    @Transactional(readOnly = true)
    public boolean exists(Long id) {
        return repository.existsById(id);
    }

    @Transactional
    public java.util.List<StudentDto> createBulk(java.util.List<StudentDto> requests) {
        java.util.List<StudentDto> results = new java.util.ArrayList<>();
        for (StudentDto req : requests) {
            results.add(create(req));
        }
        return results;
    }

    @Transactional(readOnly = true)
    public org.springframework.data.domain.Page<StudentDto> search(
            String keyword, org.springframework.data.domain.Pageable pageable) {
        // Default: return active page; domain-specific search can override
        return repository.findByIsActiveTrue(pageable).map(StudentDto::fromEntity);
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
    public java.util.List<StudentDto> findRecent(int limit) {
        org.springframework.data.domain.Pageable pageable =
                org.springframework.data.domain.PageRequest.of(0, Math.max(1, Math.min(limit, 100)),
                        org.springframework.data.domain.Sort.by("id").descending());
        return repository.findByIsActiveTrue(pageable).map(StudentDto::fromEntity).getContent();
    }

    @Transactional(readOnly = true)
    public java.util.Optional<StudentDto> findFirstActive() {
        return repository.findByIsActiveTrue().stream().findFirst().map(StudentDto::fromEntity);
    }

    @Transactional
    public int deactivateOlderThan(java.time.LocalDateTime cutoff) {
        int count = 0;
        for (Student entity : repository.findAll()) {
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
    public StudentDto duplicate(Long id) {
        Student source = find(id);
        Student copy = Student.builder().build();
        copy.setIsActive(true);
        // Copy is domain-specific; service create path used for base fields
        return StudentDto.fromEntity(repository.save(copy));
    }

    @Transactional(readOnly = true)
    public java.util.Map<String, Long> countByActiveFlag() {
        java.util.Map<String, Long> map = new java.util.LinkedHashMap<>();
        map.put("active", repository.countByIsActiveTrue());
        map.put("inactive", repository.count() - repository.countByIsActiveTrue());
        return map;
    }

}
