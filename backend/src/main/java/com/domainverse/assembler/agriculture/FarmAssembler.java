package com.domainverse.assembler.agriculture;

import com.domainverse.dto.agriculture.FarmDto;
import com.domainverse.entity.agriculture.Farm;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Component;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class FarmAssembler {

    public FarmDto toModel(Farm entity) {
        return FarmDto.fromEntity(entity);
    }

    public List<FarmDto> toModelList(List<Farm> entities) {
        if (entities == null) return List.of();
        return entities.stream().map(this::toModel).collect(Collectors.toList());
    }

    public List<FarmDto> toModelList(Page<Farm> page) {
        if (page == null) return List.of();
        return page.getContent().stream().map(this::toModel).collect(Collectors.toList());
    }

    public FarmDto toModelSafe(Farm entity) {
        try {
            return toModel(entity);
        } catch (Exception e) {
            return null;
        }
    }

    public long countActive(List<Farm> entities) {
        if (entities == null) return 0;
        return entities.stream().filter(e -> Boolean.TRUE.equals(e.getIsActive())).count();
    }
}
