package com.domainverse.service.insurance;

import com.domainverse.dto.PageResponse;
import com.domainverse.dto.insurance.InsuranceCustomerDto;
import org.springframework.data.domain.Pageable;

public interface InsuranceCustomerService {
    PageResponse<InsuranceCustomerDto> getAll(Pageable pageable);
    InsuranceCustomerDto getById(Long id);
    InsuranceCustomerDto create(InsuranceCustomerDto request);
    InsuranceCustomerDto update(Long id, InsuranceCustomerDto request);
    void delete(Long id);

    long countActive();
    java.util.List<InsuranceCustomerDto> listActive();
    InsuranceCustomerDto activate(Long id);
    InsuranceCustomerDto deactivate(Long id);
    boolean exists(Long id);
    java.util.List<InsuranceCustomerDto> createBulk(java.util.List<InsuranceCustomerDto> requests);
    void softDeleteAll(java.util.List<Long> ids);

}
