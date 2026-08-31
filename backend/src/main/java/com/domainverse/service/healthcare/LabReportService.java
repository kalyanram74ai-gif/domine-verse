package com.domainverse.service.healthcare;

import com.domainverse.dto.PageResponse;
import com.domainverse.dto.healthcare.LabReportDto;
import org.springframework.data.domain.Pageable;

public interface LabReportService {

    PageResponse<LabReportDto> getAll(Pageable pageable);

    LabReportDto getById(Long id);

    LabReportDto create(LabReportDto request);

    LabReportDto update(Long id, LabReportDto request);

    void delete(Long id);

    java.util.Map<String, Object> getDetailedReport(String from, String to);
    java.util.List<java.util.Map<String, Object>> getComparison(String period1, String period2);
    byte[] exportCsv();

}
