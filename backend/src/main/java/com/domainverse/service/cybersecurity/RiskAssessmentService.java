package com.domainverse.service.cybersecurity;

import com.domainverse.dto.PageResponse;
import com.domainverse.dto.cybersecurity.RiskAssessmentDto;
import org.springframework.data.domain.Pageable;

public interface RiskAssessmentService {

    PageResponse<RiskAssessmentDto> getAll(Pageable pageable);

    RiskAssessmentDto getById(Long id);

    RiskAssessmentDto create(RiskAssessmentDto request);

    RiskAssessmentDto update(Long id, RiskAssessmentDto request);

    void delete(Long id);

    long countActive();
    java.util.List<RiskAssessmentDto> listActive();
    RiskAssessmentDto activate(Long id);
    RiskAssessmentDto deactivate(Long id);
    boolean exists(Long id);
    java.util.List<RiskAssessmentDto> createBulk(java.util.List<RiskAssessmentDto> requests);
    void softDeleteAll(java.util.List<Long> ids);

}
