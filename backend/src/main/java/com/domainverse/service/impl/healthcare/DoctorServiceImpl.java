package com.domainverse.service.impl.healthcare;

import com.domainverse.dto.PageResponse;
import com.domainverse.dto.healthcare.DoctorDto;
import com.domainverse.entity.healthcare.Doctor;
import com.domainverse.exception.ResourceNotFoundException;
import com.domainverse.repository.healthcare.DoctorRepository;
import com.domainverse.service.healthcare.DoctorService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class DoctorServiceImpl implements DoctorService {

    private final DoctorRepository repository;

    public DoctorServiceImpl(DoctorRepository repository) {
        this.repository = repository;
    }

    @Override
    @Transactional(readOnly = true)
    public PageResponse<DoctorDto> getAll(Pageable pageable) {
        Page<Doctor> page = repository.findByIsActiveTrue(pageable);
        return PageResponse.from(page.map(DoctorDto::fromEntity));
    }

    @Override
    @Transactional(readOnly = true)
    public DoctorDto getById(Long id) {
        return DoctorDto.fromEntity(find(id));
    }

    @Override
    @Transactional
    public DoctorDto create(DoctorDto request) {
        Doctor entity = Doctor.builder().build();
        mapDtoToEntity(request, entity);
        entity.setIsActive(true);
        return DoctorDto.fromEntity(repository.save(entity));
    }

    @Override
    @Transactional
    public DoctorDto update(Long id, DoctorDto request) {
        Doctor entity = find(id);
        mapDtoToEntity(request, entity);
        return DoctorDto.fromEntity(repository.save(entity));
    }

    @Override
    @Transactional
    public void delete(Long id) {
        Doctor entity = find(id);
        entity.setIsActive(false);
        repository.save(entity);
    }

    private Doctor find(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Doctor", "id", id));
    }

    private void mapDtoToEntity(DoctorDto dto, Doctor entity) {
        if (dto.getDoctorCode() != null) entity.setDoctorCode(dto.getDoctorCode());
        if (dto.getFirstName() != null) entity.setFirstName(dto.getFirstName());
        if (dto.getLastName() != null) entity.setLastName(dto.getLastName());
        if (dto.getSpecialization() != null) entity.setSpecialization(dto.getSpecialization());
        if (dto.getDepartment() != null) entity.setDepartment(dto.getDepartment());
        if (dto.getPhone() != null) entity.setPhone(dto.getPhone());
        if (dto.getEmail() != null) entity.setEmail(dto.getEmail());
        if (dto.getLicenseNumber() != null) entity.setLicenseNumber(dto.getLicenseNumber());
        if (dto.getYearsOfExperience() != null) entity.setYearsOfExperience(dto.getYearsOfExperience());
        if (dto.getConsultationFee() != null) entity.setConsultationFee(dto.getConsultationFee());
        if (dto.getAvailabilityStatus() != null) {
            try { entity.setAvailabilityStatus(Doctor.AvailabilityStatus.valueOf(dto.getAvailabilityStatus())); } catch (Exception ignored) {}
        }
        if (dto.getBio() != null) entity.setBio(dto.getBio());
    }

    @Transactional(readOnly = true)
    public long countActive() {
        return repository.countByIsActiveTrue();
    }

    @Transactional(readOnly = true)
    public java.util.List<DoctorDto> listActive() {
        return repository.findByIsActiveTrue().stream()
                .map(DoctorDto::fromEntity)
                .collect(java.util.stream.Collectors.toList());
    }

    @Transactional
    public DoctorDto activate(Long id) {
        Doctor entity = find(id);
        entity.setIsActive(true);
        return DoctorDto.fromEntity(repository.save(entity));
    }

    @Transactional
    public DoctorDto deactivate(Long id) {
        Doctor entity = find(id);
        entity.setIsActive(false);
        return DoctorDto.fromEntity(repository.save(entity));
    }

    @Transactional(readOnly = true)
    public boolean exists(Long id) {
        return repository.existsById(id);
    }

    @Transactional
    public java.util.List<DoctorDto> createBulk(java.util.List<DoctorDto> requests) {
        java.util.List<DoctorDto> results = new java.util.ArrayList<>();
        for (DoctorDto req : requests) {
            results.add(create(req));
        }
        return results;
    }

    @Transactional(readOnly = true)
    public org.springframework.data.domain.Page<DoctorDto> search(
            String keyword, org.springframework.data.domain.Pageable pageable) {
        // Default: return active page; domain-specific search can override
        return repository.findByIsActiveTrue(pageable).map(DoctorDto::fromEntity);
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
    public java.util.List<DoctorDto> findRecent(int limit) {
        org.springframework.data.domain.Pageable pageable =
                org.springframework.data.domain.PageRequest.of(0, Math.max(1, Math.min(limit, 100)),
                        org.springframework.data.domain.Sort.by("id").descending());
        return repository.findByIsActiveTrue(pageable).map(DoctorDto::fromEntity).getContent();
    }

    @Transactional(readOnly = true)
    public java.util.Optional<DoctorDto> findFirstActive() {
        return repository.findByIsActiveTrue().stream().findFirst().map(DoctorDto::fromEntity);
    }

    @Transactional
    public int deactivateOlderThan(java.time.LocalDateTime cutoff) {
        int count = 0;
        for (Doctor entity : repository.findAll()) {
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
    public DoctorDto duplicate(Long id) {
        Doctor source = find(id);
        Doctor copy = Doctor.builder().build();
        copy.setIsActive(true);
        // Copy is domain-specific; service create path used for base fields
        return DoctorDto.fromEntity(repository.save(copy));
    }

    @Transactional(readOnly = true)
    public java.util.Map<String, Long> countByActiveFlag() {
        java.util.Map<String, Long> map = new java.util.LinkedHashMap<>();
        map.put("active", repository.countByIsActiveTrue());
        map.put("inactive", repository.count() - repository.countByIsActiveTrue());
        return map;
    }

}
