package com.domainverse.assembler.embedded;

import com.domainverse.dto.embedded.EmbeddedDeviceDto;
import com.domainverse.entity.embedded.EmbeddedDevice;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Component;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class EmbeddedDeviceAssembler {

    public EmbeddedDeviceDto toModel(EmbeddedDevice entity) {
        return EmbeddedDeviceDto.fromEntity(entity);
    }

    public List<EmbeddedDeviceDto> toModelList(List<EmbeddedDevice> entities) {
        if (entities == null) return List.of();
        return entities.stream().map(this::toModel).collect(Collectors.toList());
    }

    public List<EmbeddedDeviceDto> toModelList(Page<EmbeddedDevice> page) {
        if (page == null) return List.of();
        return page.getContent().stream().map(this::toModel).collect(Collectors.toList());
    }

    public EmbeddedDeviceDto toModelSafe(EmbeddedDevice entity) {
        try {
            return toModel(entity);
        } catch (Exception e) {
            return null;
        }
    }

    public long countActive(List<EmbeddedDevice> entities) {
        if (entities == null) return 0;
        return entities.stream().filter(e -> Boolean.TRUE.equals(e.getIsActive())).count();
    }
}
