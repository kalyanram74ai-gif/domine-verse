package com.domainverse.service.healthcare;

import com.domainverse.dto.PageResponse;
import com.domainverse.dto.healthcare.HospitalBillingDto;
import org.springframework.data.domain.Pageable;

public interface HospitalBillingService {

    PageResponse<HospitalBillingDto> getAll(Pageable pageable);

    HospitalBillingDto getById(Long id);

    HospitalBillingDto create(HospitalBillingDto request);

    HospitalBillingDto update(Long id, HospitalBillingDto request);

    void delete(Long id);

    long countActive();
    java.util.List<HospitalBillingDto> listActive();
    HospitalBillingDto activate(Long id);
    HospitalBillingDto deactivate(Long id);
    boolean exists(Long id);
    java.util.List<HospitalBillingDto> createBulk(java.util.List<HospitalBillingDto> requests);
    void softDeleteAll(java.util.List<Long> ids);

}
