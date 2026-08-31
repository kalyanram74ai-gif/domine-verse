package com.domainverse.service.impl.healthcare;

import com.domainverse.dto.PageResponse;
import com.domainverse.dto.healthcare.LabReportDto;
import com.domainverse.entity.healthcare.LabReport;
import com.domainverse.exception.ResourceNotFoundException;
import com.domainverse.repository.healthcare.LabReportRepository;
import com.domainverse.service.healthcare.LabReportService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class LabReportServiceImpl implements LabReportService {

    private final LabReportRepository repository;

    public LabReportServiceImpl(LabReportRepository repository) {
        this.repository = repository;
    }

    @Override
    @Transactional(readOnly = true)
    public PageResponse<LabReportDto> getAll(Pageable pageable) {
        Page<LabReport> page = repository.findByIsActiveTrue(pageable);
        return PageResponse.from(page.map(LabReportDto::fromEntity));
    }

    @Override
    @Transactional(readOnly = true)
    public LabReportDto getById(Long id) {
        return LabReportDto.fromEntity(find(id));
    }

    @Override
    @Transactional
    public LabReportDto create(LabReportDto request) {
        LabReport entity = LabReport.builder().build();
        mapDtoToEntity(request, entity);
        entity.setIsActive(true);
        return LabReportDto.fromEntity(repository.save(entity));
    }

    @Override
    @Transactional
    public LabReportDto update(Long id, LabReportDto request) {
        LabReport entity = find(id);
        mapDtoToEntity(request, entity);
        return LabReportDto.fromEntity(repository.save(entity));
    }

    @Override
    @Transactional
    public void delete(Long id) {
        LabReport entity = find(id);
        entity.setIsActive(false);
        repository.save(entity);
    }

    private LabReport find(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("LabReport", "id", id));
    }

    private void mapDtoToEntity(LabReportDto dto, LabReport entity) {
        if (dto.getPatientId() != null) entity.setPatientId(dto.getPatientId());
        if (dto.getDoctorId() != null) entity.setDoctorId(dto.getDoctorId());
        if (dto.getReportCode() != null) entity.setReportCode(dto.getReportCode());
        if (dto.getTestName() != null) entity.setTestName(dto.getTestName());
        if (dto.getTestCategory() != null) entity.setTestCategory(dto.getTestCategory());
        if (dto.getResults() != null) entity.setResults(dto.getResults());
        if (dto.getNormalRange() != null) entity.setNormalRange(dto.getNormalRange());
        if (dto.getStatus() != null) {
            try { entity.setStatus(LabReport.LabStatus.valueOf(dto.getStatus())); } catch (Exception ignored) {}
        }
        if (dto.getOrderedDate() != null) entity.setOrderedDate(dto.getOrderedDate());
        if (dto.getCompletedDate() != null) entity.setCompletedDate(dto.getCompletedDate());
        if (dto.getTechnicianNotes() != null) entity.setTechnicianNotes(dto.getTechnicianNotes());
    }

    @Transactional(readOnly = true)
    public long countActive() {
        return repository.countByIsActiveTrue();
    }

    @Transactional(readOnly = true)
    public java.util.List<LabReportDto> listActive() {
        return repository.findByIsActiveTrue().stream()
                .map(LabReportDto::fromEntity)
                .collect(java.util.stream.Collectors.toList());
    }

    @Transactional
    public LabReportDto activate(Long id) {
        LabReport entity = find(id);
        entity.setIsActive(true);
        return LabReportDto.fromEntity(repository.save(entity));
    }

    @Transactional
    public LabReportDto deactivate(Long id) {
        LabReport entity = find(id);
        entity.setIsActive(false);
        return LabReportDto.fromEntity(repository.save(entity));
    }

    @Transactional(readOnly = true)
    public boolean exists(Long id) {
        return repository.existsById(id);
    }

    @Transactional
    public java.util.List<LabReportDto> createBulk(java.util.List<LabReportDto> requests) {
        java.util.List<LabReportDto> results = new java.util.ArrayList<>();
        for (LabReportDto req : requests) {
            results.add(create(req));
        }
        return results;
    }

    @Transactional(readOnly = true)
    public org.springframework.data.domain.Page<LabReportDto> search(
            String keyword, org.springframework.data.domain.Pageable pageable) {
        // Default: return active page; domain-specific search can override
        return repository.findByIsActiveTrue(pageable).map(LabReportDto::fromEntity);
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
    public java.util.Map<String, Object> getDetailedReport(String from, String to) {
        java.util.Map<String, Object> report = new java.util.LinkedHashMap<>();
        report.put("from", from);
        report.put("to", to);
        report.put("generatedAt", java.time.LocalDateTime.now().toString());
        report.put("overview", getOverviewStats());
        report.put("kpis", getKpis());
        report.put("statusDistribution", getStatusDistribution());
        report.put("monthlyTrend", getMonthlyTrend(12));
        report.put("topRecords", getTopRecords(20));
        return report;
    }

    @Transactional(readOnly = true)
    public java.util.List<java.util.Map<String, Object>> getComparison(String period1, String period2) {
        java.util.List<java.util.Map<String, Object>> result = new java.util.ArrayList<>();
        java.util.Map<String, Object> p1 = new java.util.LinkedHashMap<>();
        p1.put("period", period1);
        p1.put("stats", getStatsForPeriod(period1));
        result.add(p1);
        java.util.Map<String, Object> p2 = new java.util.LinkedHashMap<>();
        p2.put("period", period2);
        p2.put("stats", getStatsForPeriod(period2));
        result.add(p2);
        return result;
    }

    @Transactional(readOnly = true)
    public byte[] exportCsv() {
        java.util.List<java.util.Map<String, Object>> rows = exportSummary();
        StringBuilder sb = new StringBuilder("id,name,status,value\n");
        for (java.util.Map<String, Object> row : rows) {
            sb.append(row.getOrDefault("id", "")).append(",")
              .append(row.getOrDefault("name", "")).append(",")
              .append(row.getOrDefault("status", "")).append(",")
              .append(row.getOrDefault("value", "")).append("\n");
        }
        return sb.toString().getBytes(java.nio.charset.StandardCharsets.UTF_8);
    }

}
