package com.domainverse.assembler.agriculture;

import com.domainverse.dto.agriculture.CropDto;
import com.domainverse.entity.agriculture.Crop;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Component;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class CropAssembler {

    public CropDto toModel(Crop entity) {
        return CropDto.fromEntity(entity);
    }

    public List<CropDto> toModelList(List<Crop> entities) {
        if (entities == null) return List.of();
        return entities.stream().map(this::toModel).collect(Collectors.toList());
    }

    public List<CropDto> toModelList(Page<Crop> page) {
        if (page == null) return List.of();
        return page.getContent().stream().map(this::toModel).collect(Collectors.toList());
    }

    public CropDto toModelSafe(Crop entity) {
        try {
            return toModel(entity);
        } catch (Exception e) {
            return null;
        }
    }

    public long countActive(List<Crop> entities) {
        if (entities == null) return 0;
        return entities.stream().filter(e -> Boolean.TRUE.equals(e.getIsActive())).count();
    }
}
