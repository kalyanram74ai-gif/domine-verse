package com.domainverse.service.impl.healthcare;

import com.domainverse.dto.PageResponse;
import com.domainverse.dto.healthcare.PatientDto;
import com.domainverse.entity.healthcare.Patient;
import com.domainverse.exception.ResourceNotFoundException;
import com.domainverse.repository.healthcare.PatientRepository;
import com.domainverse.service.healthcare.PatientService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class PatientServiceImpl implements PatientService {

    private final PatientRepository repository;

    public PatientServiceImpl(PatientRepository repository) {
        this.repository = repository;
    }

    @Override
    @Transactional(readOnly = true)
    public PageResponse<PatientDto> getAll(Pageable pageable) {
        Page<Patient> page = repository.findByIsActiveTrue(pageable);
        return PageResponse.from(page.map(PatientDto::fromEntity));
    }

    @Override
    @Transactional(readOnly = true)
    public PatientDto getById(Long id) {
        return PatientDto.fromEntity(find(id));
    }

    @Override
    @Transactional
    public PatientDto create(PatientDto request) {
        Patient entity = Patient.builder().build();
        mapDtoToEntity(request, entity);
        entity.setIsActive(true);
        return PatientDto.fromEntity(repository.save(entity));
    }

    @Override
    @Transactional
    public PatientDto update(Long id, PatientDto request) {
        Patient entity = find(id);
        mapDtoToEntity(request, entity);
        return PatientDto.fromEntity(repository.save(entity));
    }

    @Override
    @Transactional
    public void delete(Long id) {
        Patient entity = find(id);
        entity.setIsActive(false);
        repository.save(entity);
    }

    private Patient find(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Patient", "id", id));
    }

    private void mapDtoToEntity(PatientDto dto, Patient entity) {
        if (dto.getPatientCode() != null) entity.setPatientCode(dto.getPatientCode());
        if (dto.getFirstName() != null) entity.setFirstName(dto.getFirstName());
        if (dto.getLastName() != null) entity.setLastName(dto.getLastName());
        if (dto.getDateOfBirth() != null) entity.setDateOfBirth(dto.getDateOfBirth());
        if (dto.getGender() != null) entity.setGender(dto.getGender());
        if (dto.getPhone() != null) entity.setPhone(dto.getPhone());
        if (dto.getEmail() != null) entity.setEmail(dto.getEmail());
        if (dto.getAddress() != null) entity.setAddress(dto.getAddress());
        if (dto.getBloodGroup() != null) entity.setBloodGroup(dto.getBloodGroup());
        if (dto.getEmergencyContact() != null) entity.setEmergencyContact(dto.getEmergencyContact());
        if (dto.getEmergencyPhone() != null) entity.setEmergencyPhone(dto.getEmergencyPhone());
        if (dto.getMedicalHistory() != null) entity.setMedicalHistory(dto.getMedicalHistory());
        if (dto.getAllergies() != null) entity.setAllergies(dto.getAllergies());
        if (dto.getInsuranceNumber() != null) entity.setInsuranceNumber(dto.getInsuranceNumber());
        if (dto.getStatus() != null) {
            try { entity.setStatus(Patient.PatientStatus.valueOf(dto.getStatus())); } catch (Exception ignored) {}
        }
    }

    @Transactional(readOnly = true)
    public long countActive() {
        return repository.countByIsActiveTrue();
    }

    @Transactional(readOnly = true)
    public java.util.List<PatientDto> listActive() {
        return repository.findByIsActiveTrue().stream()
                .map(PatientDto::fromEntity)
                .collect(java.util.stream.Collectors.toList());
    }

    @Transactional
    public PatientDto activate(Long id) {
        Patient entity = find(id);
        entity.setIsActive(true);
        return PatientDto.fromEntity(repository.save(entity));
    }

    @Transactional
    public PatientDto deactivate(Long id) {
        Patient entity = find(id);
        entity.setIsActive(false);
        return PatientDto.fromEntity(repository.save(entity));
    }

    @Transactional(readOnly = true)
    public boolean exists(Long id) {
        return repository.existsById(id);
    }

    @Transactional
    public java.util.List<PatientDto> createBulk(java.util.List<PatientDto> requests) {
        java.util.List<PatientDto> results = new java.util.ArrayList<>();
        for (PatientDto req : requests) {
            results.add(create(req));
        }
        return results;
    }

    @Transactional(readOnly = true)
    public org.springframework.data.domain.Page<PatientDto> search(
            String keyword, org.springframework.data.domain.Pageable pageable) {
        // Default: return active page; domain-specific search can override
        return repository.findByIsActiveTrue(pageable).map(PatientDto::fromEntity);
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
    public java.util.List<PatientDto> findRecent(int limit) {
        org.springframework.data.domain.Pageable pageable =
                org.springframework.data.domain.PageRequest.of(0, Math.max(1, Math.min(limit, 100)),
                        org.springframework.data.domain.Sort.by("id").descending());
        return repository.findByIsActiveTrue(pageable).map(PatientDto::fromEntity).getContent();
    }

    @Transactional(readOnly = true)
    public java.util.Optional<PatientDto> findFirstActive() {
        return repository.findByIsActiveTrue().stream().findFirst().map(PatientDto::fromEntity);
    }

    @Transactional
    public int deactivateOlderThan(java.time.LocalDateTime cutoff) {
        int count = 0;
        for (Patient entity : repository.findAll()) {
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
    public PatientDto duplicate(Long id) {
        Patient source = find(id);
        Patient copy = Patient.builder().build();
        copy.setIsActive(true);
        // Copy is domain-specific; service create path used for base fields
        return PatientDto.fromEntity(repository.save(copy));
    }

    @Transactional(readOnly = true)
    public java.util.Map<String, Long> countByActiveFlag() {
        java.util.Map<String, Long> map = new java.util.LinkedHashMap<>();
        map.put("active", repository.countByIsActiveTrue());
        map.put("inactive", repository.count() - repository.countByIsActiveTrue());
        return map;
    }

}
