package com.domainverse.assembler.logistics;

import com.domainverse.dto.logistics.VehicleDto;
import com.domainverse.entity.logistics.Vehicle;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Component;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class VehicleAssembler {

    public VehicleDto toModel(Vehicle entity) {
        return VehicleDto.fromEntity(entity);
    }

    public List<VehicleDto> toModelList(List<Vehicle> entities) {
        if (entities == null) return List.of();
        return entities.stream().map(this::toModel).collect(Collectors.toList());
    }

    public List<VehicleDto> toModelList(Page<Vehicle> page) {
        if (page == null) return List.of();
        return page.getContent().stream().map(this::toModel).collect(Collectors.toList());
    }

    public VehicleDto toModelSafe(Vehicle entity) {
        try {
            return toModel(entity);
        } catch (Exception e) {
            return null;
        }
    }

    public long countActive(List<Vehicle> entities) {
        if (entities == null) return 0;
        return entities.stream().filter(e -> Boolean.TRUE.equals(e.getIsActive())).count();
    }
}
