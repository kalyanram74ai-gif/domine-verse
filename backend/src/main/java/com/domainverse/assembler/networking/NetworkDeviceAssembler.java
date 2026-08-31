package com.domainverse.assembler.networking;

import com.domainverse.dto.networking.NetworkDeviceDto;
import com.domainverse.entity.networking.NetworkDevice;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Component;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class NetworkDeviceAssembler {

    public NetworkDeviceDto toModel(NetworkDevice entity) {
        return NetworkDeviceDto.fromEntity(entity);
    }

    public List<NetworkDeviceDto> toModelList(List<NetworkDevice> entities) {
        if (entities == null) return List.of();
        return entities.stream().map(this::toModel).collect(Collectors.toList());
    }

    public List<NetworkDeviceDto> toModelList(Page<NetworkDevice> page) {
        if (page == null) return List.of();
        return page.getContent().stream().map(this::toModel).collect(Collectors.toList());
    }

    public NetworkDeviceDto toModelSafe(NetworkDevice entity) {
        try {
            return toModel(entity);
        } catch (Exception e) {
            return null;
        }
    }

    public long countActive(List<NetworkDevice> entities) {
        if (entities == null) return 0;
        return entities.stream().filter(e -> Boolean.TRUE.equals(e.getIsActive())).count();
    }
}
