package com.domainverse.assembler.legal;

import com.domainverse.dto.legal.LawyerDto;
import com.domainverse.entity.legal.Lawyer;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Component;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class LawyerAssembler {

    public LawyerDto toModel(Lawyer entity) {
        return LawyerDto.fromEntity(entity);
    }

    public List<LawyerDto> toModelList(List<Lawyer> entities) {
        if (entities == null) return List.of();
        return entities.stream().map(this::toModel).collect(Collectors.toList());
    }

    public List<LawyerDto> toModelList(Page<Lawyer> page) {
        if (page == null) return List.of();
        return page.getContent().stream().map(this::toModel).collect(Collectors.toList());
    }

    public LawyerDto toModelSafe(Lawyer entity) {
        try {
            return toModel(entity);
        } catch (Exception e) {
            return null;
        }
    }

    public long countActive(List<Lawyer> entities) {
        if (entities == null) return 0;
        return entities.stream().filter(e -> Boolean.TRUE.equals(e.getIsActive())).count();
    }
}
