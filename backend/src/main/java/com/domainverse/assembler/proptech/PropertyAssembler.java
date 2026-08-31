package com.domainverse.assembler.proptech;

import com.domainverse.dto.proptech.PropertyDto;
import com.domainverse.entity.proptech.Property;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Component;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class PropertyAssembler {

    public PropertyDto toModel(Property entity) {
        return PropertyDto.fromEntity(entity);
    }

    public List<PropertyDto> toModelList(List<Property> entities) {
        if (entities == null) return List.of();
        return entities.stream().map(this::toModel).collect(Collectors.toList());
    }

    public List<PropertyDto> toModelList(Page<Property> page) {
        if (page == null) return List.of();
        return page.getContent().stream().map(this::toModel).collect(Collectors.toList());
    }

    public PropertyDto toModelSafe(Property entity) {
        try {
            return toModel(entity);
        } catch (Exception e) {
            return null;
        }
    }

    public long countActive(List<Property> entities) {
        if (entities == null) return 0;
        return entities.stream().filter(e -> Boolean.TRUE.equals(e.getIsActive())).count();
    }
}
