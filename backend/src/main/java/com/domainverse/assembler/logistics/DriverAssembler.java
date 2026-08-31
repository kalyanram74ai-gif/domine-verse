package com.domainverse.assembler.logistics;

import com.domainverse.dto.logistics.DriverDto;
import com.domainverse.entity.logistics.Driver;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Component;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class DriverAssembler {

    public DriverDto toModel(Driver entity) {
        return DriverDto.fromEntity(entity);
    }

    public List<DriverDto> toModelList(List<Driver> entities) {
        if (entities == null) return List.of();
        return entities.stream().map(this::toModel).collect(Collectors.toList());
    }

    public List<DriverDto> toModelList(Page<Driver> page) {
        if (page == null) return List.of();
        return page.getContent().stream().map(this::toModel).collect(Collectors.toList());
    }

    public DriverDto toModelSafe(Driver entity) {
        try {
            return toModel(entity);
        } catch (Exception e) {
            return null;
        }
    }

    public long countActive(List<Driver> entities) {
        if (entities == null) return 0;
        return entities.stream().filter(e -> Boolean.TRUE.equals(e.getIsActive())).count();
    }
}
