package com.domainverse.service.proptech;

import com.domainverse.dto.PageResponse;
import com.domainverse.dto.proptech.RentalDto;
import org.springframework.data.domain.Pageable;

public interface RentalService {
    PageResponse<RentalDto> getAll(Pageable pageable);
    RentalDto getById(Long id);
    RentalDto create(RentalDto request);
    RentalDto update(Long id, RentalDto request);
    void delete(Long id);

    long countActive();
    java.util.List<RentalDto> listActive();
    RentalDto activate(Long id);
    RentalDto deactivate(Long id);
    boolean exists(Long id);
    java.util.List<RentalDto> createBulk(java.util.List<RentalDto> requests);
    void softDeleteAll(java.util.List<Long> ids);

}
