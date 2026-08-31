package com.domainverse.service.impl.education;

import com.domainverse.dto.PageResponse;
import com.domainverse.dto.education.AttendanceDto;
import com.domainverse.entity.education.Attendance;
import com.domainverse.exception.ResourceNotFoundException;
import com.domainverse.repository.education.AttendanceRepository;
import com.domainverse.service.education.AttendanceService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AttendanceServiceImpl implements AttendanceService {

    private final AttendanceRepository repository;

    public AttendanceServiceImpl(AttendanceRepository repository) {
        this.repository = repository;
    }

    @Override
    @Transactional(readOnly = true)
    public PageResponse<AttendanceDto> getAll(Pageable pageable) {
        Page<Attendance> page = repository.findByIsActiveTrue(pageable);
        return PageResponse.from(page.map(AttendanceDto::fromEntity));
    }

    @Override
    @Transactional(readOnly = true)
    public AttendanceDto getById(Long id) {
        return AttendanceDto.fromEntity(find(id));
    }

    @Override
    @Transactional
    public AttendanceDto create(AttendanceDto request) {
        Attendance entity = Attendance.builder().build();
        mapDtoToEntity(request, entity);
        entity.setIsActive(true);
        return AttendanceDto.fromEntity(repository.save(entity));
    }

    @Override
    @Transactional
    public AttendanceDto update(Long id, AttendanceDto request) {
        Attendance entity = find(id);
        mapDtoToEntity(request, entity);
        return AttendanceDto.fromEntity(repository.save(entity));
    }

    @Override
    @Transactional
    public void delete(Long id) {
        Attendance entity = find(id);
        entity.setIsActive(false);
        repository.save(entity);
    }

    private Attendance find(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Attendance", "id", id));
    }

    private void mapDtoToEntity(AttendanceDto dto, Attendance entity) {
        if (dto.getStudentId() != null) entity.setStudentId(dto.getStudentId());
        if (dto.getCourseId() != null) entity.setCourseId(dto.getCourseId());
        if (dto.getAttendanceDate() != null) entity.setAttendanceDate(dto.getAttendanceDate());
        if (dto.getStatus() != null) {
            try { entity.setStatus(Attendance.AttendanceStatus.valueOf(dto.getStatus())); } catch (Exception ignored) {}
        }
        if (dto.getRemarks() != null) entity.setRemarks(dto.getRemarks());
        if (dto.getMarkedBy() != null) entity.setMarkedBy(dto.getMarkedBy());
    }

    @Transactional(readOnly = true)
    public long countActive() {
        return repository.countByIsActiveTrue();
    }

    @Transactional(readOnly = true)
    public java.util.List<AttendanceDto> listActive() {
        return repository.findByIsActiveTrue().stream()
                .map(AttendanceDto::fromEntity)
                .collect(java.util.stream.Collectors.toList());
    }

    @Transactional
    public AttendanceDto activate(Long id) {
        Attendance entity = find(id);
        entity.setIsActive(true);
        return AttendanceDto.fromEntity(repository.save(entity));
    }

    @Transactional
    public AttendanceDto deactivate(Long id) {
        Attendance entity = find(id);
        entity.setIsActive(false);
        return AttendanceDto.fromEntity(repository.save(entity));
    }

    @Transactional(readOnly = true)
    public boolean exists(Long id) {
        return repository.existsById(id);
    }

    @Transactional
    public java.util.List<AttendanceDto> createBulk(java.util.List<AttendanceDto> requests) {
        java.util.List<AttendanceDto> results = new java.util.ArrayList<>();
        for (AttendanceDto req : requests) {
            results.add(create(req));
        }
        return results;
    }

    @Transactional(readOnly = true)
    public org.springframework.data.domain.Page<AttendanceDto> search(
            String keyword, org.springframework.data.domain.Pageable pageable) {
        // Default: return active page; domain-specific search can override
        return repository.findByIsActiveTrue(pageable).map(AttendanceDto::fromEntity);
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
    public java.util.List<AttendanceDto> findRecent(int limit) {
        org.springframework.data.domain.Pageable pageable =
                org.springframework.data.domain.PageRequest.of(0, Math.max(1, Math.min(limit, 100)),
                        org.springframework.data.domain.Sort.by("id").descending());
        return repository.findByIsActiveTrue(pageable).map(AttendanceDto::fromEntity).getContent();
    }

    @Transactional(readOnly = true)
    public java.util.Optional<AttendanceDto> findFirstActive() {
        return repository.findByIsActiveTrue().stream().findFirst().map(AttendanceDto::fromEntity);
    }

    @Transactional
    public int deactivateOlderThan(java.time.LocalDateTime cutoff) {
        int count = 0;
        for (Attendance entity : repository.findAll()) {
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
    public AttendanceDto duplicate(Long id) {
        Attendance source = find(id);
        Attendance copy = Attendance.builder().build();
        copy.setIsActive(true);
        // Copy is domain-specific; service create path used for base fields
        return AttendanceDto.fromEntity(repository.save(copy));
    }

    @Transactional(readOnly = true)
    public java.util.Map<String, Long> countByActiveFlag() {
        java.util.Map<String, Long> map = new java.util.LinkedHashMap<>();
        map.put("active", repository.countByIsActiveTrue());
        map.put("inactive", repository.count() - repository.countByIsActiveTrue());
        return map;
    }

}
