package com.domainverse.service.impl.healthcare;

import com.domainverse.dto.PageResponse;
import com.domainverse.dto.healthcare.AppointmentDto;
import com.domainverse.entity.healthcare.Appointment;
import com.domainverse.exception.ResourceNotFoundException;
import com.domainverse.repository.healthcare.AppointmentRepository;
import com.domainverse.service.healthcare.AppointmentService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AppointmentServiceImpl implements AppointmentService {

    private final AppointmentRepository repository;

    public AppointmentServiceImpl(AppointmentRepository repository) {
        this.repository = repository;
    }

    @Override
    @Transactional(readOnly = true)
    public PageResponse<AppointmentDto> getAll(Pageable pageable) {
        Page<Appointment> page = repository.findByIsActiveTrue(pageable);
        return PageResponse.from(page.map(AppointmentDto::fromEntity));
    }

    @Override
    @Transactional(readOnly = true)
    public AppointmentDto getById(Long id) {
        return AppointmentDto.fromEntity(find(id));
    }

    @Override
    @Transactional
    public AppointmentDto create(AppointmentDto request) {
        Appointment entity = Appointment.builder().build();
        mapDtoToEntity(request, entity);
        entity.setIsActive(true);
        return AppointmentDto.fromEntity(repository.save(entity));
    }

    @Override
    @Transactional
    public AppointmentDto update(Long id, AppointmentDto request) {
        Appointment entity = find(id);
        mapDtoToEntity(request, entity);
        return AppointmentDto.fromEntity(repository.save(entity));
    }

    @Override
    @Transactional
    public void delete(Long id) {
        Appointment entity = find(id);
        entity.setIsActive(false);
        repository.save(entity);
    }

    private Appointment find(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Appointment", "id", id));
    }

    private void mapDtoToEntity(AppointmentDto dto, Appointment entity) {
        if (dto.getAppointmentCode() != null) entity.setAppointmentCode(dto.getAppointmentCode());
        if (dto.getPatientId() != null) entity.setPatientId(dto.getPatientId());
        if (dto.getDoctorId() != null) entity.setDoctorId(dto.getDoctorId());
        if (dto.getDepartmentId() != null) entity.setDepartmentId(dto.getDepartmentId());
        if (dto.getAppointmentDate() != null) entity.setAppointmentDate(dto.getAppointmentDate());
        if (dto.getAppointmentTime() != null) entity.setAppointmentTime(dto.getAppointmentTime());
        if (dto.getDurationMinutes() != null) entity.setDurationMinutes(dto.getDurationMinutes());
        if (dto.getReason() != null) entity.setReason(dto.getReason());
        if (dto.getStatus() != null) {
            try { entity.setStatus(Appointment.AppointmentStatus.valueOf(dto.getStatus())); } catch (Exception ignored) {}
        }
        if (dto.getNotes() != null) entity.setNotes(dto.getNotes());
        if (dto.getCancellationReason() != null) entity.setCancellationReason(dto.getCancellationReason());
    }

    @Transactional(readOnly = true)
    public long countActive() {
        return repository.countByIsActiveTrue();
    }

    @Transactional(readOnly = true)
    public java.util.List<AppointmentDto> listActive() {
        return repository.findByIsActiveTrue().stream()
                .map(AppointmentDto::fromEntity)
                .collect(java.util.stream.Collectors.toList());
    }

    @Transactional
    public AppointmentDto activate(Long id) {
        Appointment entity = find(id);
        entity.setIsActive(true);
        return AppointmentDto.fromEntity(repository.save(entity));
    }

    @Transactional
    public AppointmentDto deactivate(Long id) {
        Appointment entity = find(id);
        entity.setIsActive(false);
        return AppointmentDto.fromEntity(repository.save(entity));
    }

    @Transactional(readOnly = true)
    public boolean exists(Long id) {
        return repository.existsById(id);
    }

    @Transactional
    public java.util.List<AppointmentDto> createBulk(java.util.List<AppointmentDto> requests) {
        java.util.List<AppointmentDto> results = new java.util.ArrayList<>();
        for (AppointmentDto req : requests) {
            results.add(create(req));
        }
        return results;
    }

    @Transactional(readOnly = true)
    public org.springframework.data.domain.Page<AppointmentDto> search(
            String keyword, org.springframework.data.domain.Pageable pageable) {
        // Default: return active page; domain-specific search can override
        return repository.findByIsActiveTrue(pageable).map(AppointmentDto::fromEntity);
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
    public java.util.List<AppointmentDto> findRecent(int limit) {
        org.springframework.data.domain.Pageable pageable =
                org.springframework.data.domain.PageRequest.of(0, Math.max(1, Math.min(limit, 100)),
                        org.springframework.data.domain.Sort.by("id").descending());
        return repository.findByIsActiveTrue(pageable).map(AppointmentDto::fromEntity).getContent();
    }

    @Transactional(readOnly = true)
    public java.util.Optional<AppointmentDto> findFirstActive() {
        return repository.findByIsActiveTrue().stream().findFirst().map(AppointmentDto::fromEntity);
    }

    @Transactional
    public int deactivateOlderThan(java.time.LocalDateTime cutoff) {
        int count = 0;
        for (Appointment entity : repository.findAll()) {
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
    public AppointmentDto duplicate(Long id) {
        Appointment source = find(id);
        Appointment copy = Appointment.builder().build();
        copy.setIsActive(true);
        // Copy is domain-specific; service create path used for base fields
        return AppointmentDto.fromEntity(repository.save(copy));
    }

    @Transactional(readOnly = true)
    public java.util.Map<String, Long> countByActiveFlag() {
        java.util.Map<String, Long> map = new java.util.LinkedHashMap<>();
        map.put("active", repository.countByIsActiveTrue());
        map.put("inactive", repository.count() - repository.countByIsActiveTrue());
        return map;
    }

}
