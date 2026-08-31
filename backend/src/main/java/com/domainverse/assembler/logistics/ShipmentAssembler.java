package com.domainverse.assembler.logistics;

import com.domainverse.dto.logistics.ShipmentDto;
import com.domainverse.entity.logistics.Shipment;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Component;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class ShipmentAssembler {

    public ShipmentDto toModel(Shipment entity) {
        return ShipmentDto.fromEntity(entity);
    }

    public List<ShipmentDto> toModelList(List<Shipment> entities) {
        if (entities == null) return List.of();
        return entities.stream().map(this::toModel).collect(Collectors.toList());
    }

    public List<ShipmentDto> toModelList(Page<Shipment> page) {
        if (page == null) return List.of();
        return page.getContent().stream().map(this::toModel).collect(Collectors.toList());
    }

    public ShipmentDto toModelSafe(Shipment entity) {
        try {
            return toModel(entity);
        } catch (Exception e) {
            return null;
        }
    }

    public long countActive(List<Shipment> entities) {
        if (entities == null) return 0;
        return entities.stream().filter(e -> Boolean.TRUE.equals(e.getIsActive())).count();
    }
}
