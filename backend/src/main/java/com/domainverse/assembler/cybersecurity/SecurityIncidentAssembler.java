package com.domainverse.assembler.cybersecurity;

import com.domainverse.dto.cybersecurity.SecurityIncidentDto;
import com.domainverse.entity.cybersecurity.SecurityIncident;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Component;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class SecurityIncidentAssembler {

    public SecurityIncidentDto toModel(SecurityIncident entity) {
        return SecurityIncidentDto.fromEntity(entity);
    }

    public List<SecurityIncidentDto> toModelList(List<SecurityIncident> entities) {
        if (entities == null) return List.of();
        return entities.stream().map(this::toModel).collect(Collectors.toList());
    }

    public List<SecurityIncidentDto> toModelList(Page<SecurityIncident> page) {
        if (page == null) return List.of();
        return page.getContent().stream().map(this::toModel).collect(Collectors.toList());
    }

    public SecurityIncidentDto toModelSafe(SecurityIncident entity) {
        try {
            return toModel(entity);
        } catch (Exception e) {
            return null;
        }
    }

    public long countActive(List<SecurityIncident> entities) {
        if (entities == null) return 0;
        return entities.stream().filter(e -> Boolean.TRUE.equals(e.getIsActive())).count();
    }
}
