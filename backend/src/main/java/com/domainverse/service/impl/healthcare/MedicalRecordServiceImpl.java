package com.domainverse.service.impl.healthcare;

import com.domainverse.dto.PageResponse;
import com.domainverse.dto.healthcare.MedicalRecordDto;
import com.domainverse.entity.healthcare.MedicalRecord;
import com.domainverse.exception.ResourceNotFoundException;
import com.domainverse.repository.healthcare.MedicalRecordRepository;
import com.domainverse.service.healthcare.MedicalRecordService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class MedicalRecordServiceImpl implements MedicalRecordService {

    private final MedicalRecordRepository repository;

    public MedicalRecordServiceImpl(MedicalRecordRepository repository) {
        this.repository = repository;
    }

    @Override
    @Transactional(readOnly = true)
    public PageResponse<MedicalRecordDto> getAll(Pageable pageable) {
        Page<MedicalRecord> page = repository.findByIsActiveTrue(pageable);
        return PageResponse.from(page.map(MedicalRecordDto::fromEntity));
    }

    @Override
    @Transactional(readOnly = true)
    public MedicalRecordDto getById(Long id) {
        return MedicalRecordDto.fromEntity(find(id));
    }

    @Override
    @Transactional
    public MedicalRecordDto create(MedicalRecordDto request) {
        MedicalRecord entity = MedicalRecord.builder().build();
        mapDtoToEntity(request, entity);
        entity.setIsActive(true);
        return MedicalRecordDto.fromEntity(repository.save(entity));
    }

    @Override
    @Transactional
    public MedicalRecordDto update(Long id, MedicalRecordDto request) {
        MedicalRecord entity = find(id);
        mapDtoToEntity(request, entity);
        return MedicalRecordDto.fromEntity(repository.save(entity));
    }

    @Override
    @Transactional
    public void delete(Long id) {
        MedicalRecord entity = find(id);
        entity.setIsActive(false);
        repository.save(entity);
    }

    private MedicalRecord find(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("MedicalRecord", "id", id));
    }

    private void mapDtoToEntity(MedicalRecordDto dto, MedicalRecord entity) {
        if (dto.getPatientId() != null) entity.setPatientId(dto.getPatientId());
        if (dto.getDoctorId() != null) entity.setDoctorId(dto.getDoctorId());
        if (dto.getAppointmentId() != null) entity.setAppointmentId(dto.getAppointmentId());
        if (dto.getRecordType() != null) entity.setRecordType(dto.getRecordType());
        if (dto.getDiagnosis() != null) entity.setDiagnosis(dto.getDiagnosis());
        if (dto.getSymptoms() != null) entity.setSymptoms(dto.getSymptoms());
        if (dto.getTreatment() != null) entity.setTreatment(dto.getTreatment());
        if (dto.getPrescriptions() != null) entity.setPrescriptions(dto.getPrescriptions());
        if (dto.getLabResults() != null) entity.setLabResults(dto.getLabResults());
        if (dto.getVitalSigns() != null) entity.setVitalSigns(dto.getVitalSigns());
        if (dto.getRecordDate() != null) entity.setRecordDate(dto.getRecordDate());
        if (dto.getFollowUpDate() != null) entity.setFollowUpDate(dto.getFollowUpDate());
    }

    @Transactional(readOnly = true)
    public long countActive() {
        return repository.countByIsActiveTrue();
    }

    @Transactional(readOnly = true)
    public java.util.List<MedicalRecordDto> listActive() {
        return repository.findByIsActiveTrue().stream()
                .map(MedicalRecordDto::fromEntity)
                .collect(java.util.stream.Collectors.toList());
    }

    @Transactional
    public MedicalRecordDto activate(Long id) {
        MedicalRecord entity = find(id);
        entity.setIsActive(true);
        return MedicalRecordDto.fromEntity(repository.save(entity));
    }

    @Transactional
    public MedicalRecordDto deactivate(Long id) {
        MedicalRecord entity = find(id);
        entity.setIsActive(false);
        return MedicalRecordDto.fromEntity(repository.save(entity));
    }

    @Transactional(readOnly = true)
    public boolean exists(Long id) {
        return repository.existsById(id);
    }

    @Transactional
    public java.util.List<MedicalRecordDto> createBulk(java.util.List<MedicalRecordDto> requests) {
        java.util.List<MedicalRecordDto> results = new java.util.ArrayList<>();
        for (MedicalRecordDto req : requests) {
            results.add(create(req));
        }
        return results;
    }

    @Transactional(readOnly = true)
    public org.springframework.data.domain.Page<MedicalRecordDto> search(
            String keyword, org.springframework.data.domain.Pageable pageable) {
        // Default: return active page; domain-specific search can override
        return repository.findByIsActiveTrue(pageable).map(MedicalRecordDto::fromEntity);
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
    public java.util.List<MedicalRecordDto> findRecent(int limit) {
        org.springframework.data.domain.Pageable pageable =
                org.springframework.data.domain.PageRequest.of(0, Math.max(1, Math.min(limit, 100)),
                        org.springframework.data.domain.Sort.by("id").descending());
        return repository.findByIsActiveTrue(pageable).map(MedicalRecordDto::fromEntity).getContent();
    }

    @Transactional(readOnly = true)
    public java.util.Optional<MedicalRecordDto> findFirstActive() {
        return repository.findByIsActiveTrue().stream().findFirst().map(MedicalRecordDto::fromEntity);
    }

    @Transactional
    public int deactivateOlderThan(java.time.LocalDateTime cutoff) {
        int count = 0;
        for (MedicalRecord entity : repository.findAll()) {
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
    public MedicalRecordDto duplicate(Long id) {
        MedicalRecord source = find(id);
        MedicalRecord copy = MedicalRecord.builder().build();
        copy.setIsActive(true);
        // Copy is domain-specific; service create path used for base fields
        return MedicalRecordDto.fromEntity(repository.save(copy));
    }

    @Transactional(readOnly = true)
    public java.util.Map<String, Long> countByActiveFlag() {
        java.util.Map<String, Long> map = new java.util.LinkedHashMap<>();
        map.put("active", repository.countByIsActiveTrue());
        map.put("inactive", repository.count() - repository.countByIsActiveTrue());
        return map;
    }

}
