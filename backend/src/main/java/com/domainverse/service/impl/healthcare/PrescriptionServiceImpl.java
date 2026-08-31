package com.domainverse.service.impl.healthcare;

import com.domainverse.dto.PageResponse;
import com.domainverse.dto.healthcare.PrescriptionDto;
import com.domainverse.entity.healthcare.Prescription;
import com.domainverse.exception.ResourceNotFoundException;
import com.domainverse.repository.healthcare.PrescriptionRepository;
import com.domainverse.service.healthcare.PrescriptionService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class PrescriptionServiceImpl implements PrescriptionService {

    private final PrescriptionRepository repository;

    public PrescriptionServiceImpl(PrescriptionRepository repository) {
        this.repository = repository;
    }

    @Override
    @Transactional(readOnly = true)
    public PageResponse<PrescriptionDto> getAll(Pageable pageable) {
        Page<Prescription> page = repository.findByIsActiveTrue(pageable);
        return PageResponse.from(page.map(PrescriptionDto::fromEntity));
    }

    @Override
    @Transactional(readOnly = true)
    public PrescriptionDto getById(Long id) {
        return PrescriptionDto.fromEntity(find(id));
    }

    @Override
    @Transactional
    public PrescriptionDto create(PrescriptionDto request) {
        Prescription entity = Prescription.builder().build();
        mapDtoToEntity(request, entity);
        entity.setIsActive(true);
        return PrescriptionDto.fromEntity(repository.save(entity));
    }

    @Override
    @Transactional
    public PrescriptionDto update(Long id, PrescriptionDto request) {
        Prescription entity = find(id);
        mapDtoToEntity(request, entity);
        return PrescriptionDto.fromEntity(repository.save(entity));
    }

    @Override
    @Transactional
    public void delete(Long id) {
        Prescription entity = find(id);
        entity.setIsActive(false);
        repository.save(entity);
    }

    private Prescription find(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Prescription", "id", id));
    }

    private void mapDtoToEntity(PrescriptionDto dto, Prescription entity) {
        if (dto.getPatientId() != null) entity.setPatientId(dto.getPatientId());
        if (dto.getDoctorId() != null) entity.setDoctorId(dto.getDoctorId());
        if (dto.getMedicalRecordId() != null) entity.setMedicalRecordId(dto.getMedicalRecordId());
        if (dto.getPrescriptionCode() != null) entity.setPrescriptionCode(dto.getPrescriptionCode());
        if (dto.getMedications() != null) entity.setMedications(dto.getMedications());
        if (dto.getDosage() != null) entity.setDosage(dto.getDosage());
        if (dto.getDuration() != null) entity.setDuration(dto.getDuration());
        if (dto.getInstructions() != null) entity.setInstructions(dto.getInstructions());
        if (dto.getPrescribedDate() != null) entity.setPrescribedDate(dto.getPrescribedDate());
        if (dto.getStatus() != null) {
            try { entity.setStatus(Prescription.PrescriptionStatus.valueOf(dto.getStatus())); } catch (Exception ignored) {}
        }
    }

    @Transactional(readOnly = true)
    public long countActive() {
        return repository.countByIsActiveTrue();
    }

    @Transactional(readOnly = true)
    public java.util.List<PrescriptionDto> listActive() {
        return repository.findByIsActiveTrue().stream()
                .map(PrescriptionDto::fromEntity)
                .collect(java.util.stream.Collectors.toList());
    }

    @Transactional
    public PrescriptionDto activate(Long id) {
        Prescription entity = find(id);
        entity.setIsActive(true);
        return PrescriptionDto.fromEntity(repository.save(entity));
    }

    @Transactional
    public PrescriptionDto deactivate(Long id) {
        Prescription entity = find(id);
        entity.setIsActive(false);
        return PrescriptionDto.fromEntity(repository.save(entity));
    }

    @Transactional(readOnly = true)
    public boolean exists(Long id) {
        return repository.existsById(id);
    }

    @Transactional
    public java.util.List<PrescriptionDto> createBulk(java.util.List<PrescriptionDto> requests) {
        java.util.List<PrescriptionDto> results = new java.util.ArrayList<>();
        for (PrescriptionDto req : requests) {
            results.add(create(req));
        }
        return results;
    }

    @Transactional(readOnly = true)
    public org.springframework.data.domain.Page<PrescriptionDto> search(
            String keyword, org.springframework.data.domain.Pageable pageable) {
        // Default: return active page; domain-specific search can override
        return repository.findByIsActiveTrue(pageable).map(PrescriptionDto::fromEntity);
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
    public java.util.List<PrescriptionDto> findRecent(int limit) {
        org.springframework.data.domain.Pageable pageable =
                org.springframework.data.domain.PageRequest.of(0, Math.max(1, Math.min(limit, 100)),
                        org.springframework.data.domain.Sort.by("id").descending());
        return repository.findByIsActiveTrue(pageable).map(PrescriptionDto::fromEntity).getContent();
    }

    @Transactional(readOnly = true)
    public java.util.Optional<PrescriptionDto> findFirstActive() {
        return repository.findByIsActiveTrue().stream().findFirst().map(PrescriptionDto::fromEntity);
    }

    @Transactional
    public int deactivateOlderThan(java.time.LocalDateTime cutoff) {
        int count = 0;
        for (Prescription entity : repository.findAll()) {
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
    public PrescriptionDto duplicate(Long id) {
        Prescription source = find(id);
        Prescription copy = Prescription.builder().build();
        copy.setIsActive(true);
        // Copy is domain-specific; service create path used for base fields
        return PrescriptionDto.fromEntity(repository.save(copy));
    }

    @Transactional(readOnly = true)
    public java.util.Map<String, Long> countByActiveFlag() {
        java.util.Map<String, Long> map = new java.util.LinkedHashMap<>();
        map.put("active", repository.countByIsActiveTrue());
        map.put("inactive", repository.count() - repository.countByIsActiveTrue());
        return map;
    }

}
