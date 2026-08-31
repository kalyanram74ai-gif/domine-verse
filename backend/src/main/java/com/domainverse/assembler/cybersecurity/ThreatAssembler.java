package com.domainverse.assembler.cybersecurity;

import com.domainverse.dto.cybersecurity.ThreatDto;
import com.domainverse.entity.cybersecurity.Threat;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Component;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class ThreatAssembler {

    public ThreatDto toModel(Threat entity) {
        return ThreatDto.fromEntity(entity);
    }

    public List<ThreatDto> toModelList(List<Threat> entities) {
        if (entities == null) return List.of();
        return entities.stream().map(this::toModel).collect(Collectors.toList());
    }

    public List<ThreatDto> toModelList(Page<Threat> page) {
        if (page == null) return List.of();
        return page.getContent().stream().map(this::toModel).collect(Collectors.toList());
    }

    public ThreatDto toModelSafe(Threat entity) {
        try {
            return toModel(entity);
        } catch (Exception e) {
            return null;
        }
    }

    public long countActive(List<Threat> entities) {
        if (entities == null) return 0;
        return entities.stream().filter(e -> Boolean.TRUE.equals(e.getIsActive())).count();
    }
}
