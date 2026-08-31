package com.domainverse.service.agriculture;

import com.domainverse.dto.PageResponse;
import com.domainverse.dto.agriculture.IrrigationDto;
import org.springframework.data.domain.Pageable;

public interface IrrigationService {
    PageResponse<IrrigationDto> getAll(Pageable pageable);
    IrrigationDto getById(Long id);
    IrrigationDto create(IrrigationDto request);
    IrrigationDto update(Long id, IrrigationDto request);
    void delete(Long id);

    long countActive();
    java.util.List<IrrigationDto> listActive();
    IrrigationDto activate(Long id);
    IrrigationDto deactivate(Long id);
    boolean exists(Long id);
    java.util.List<IrrigationDto> createBulk(java.util.List<IrrigationDto> requests);
    void softDeleteAll(java.util.List<Long> ids);

}
