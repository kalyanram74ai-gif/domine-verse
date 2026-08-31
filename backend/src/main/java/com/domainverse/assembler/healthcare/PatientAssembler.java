package com.domainverse.assembler.healthcare;

import com.domainverse.dto.healthcare.PatientDto;
import com.domainverse.entity.healthcare.Patient;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Component;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class PatientAssembler {

    public PatientDto toModel(Patient entity) {
        return PatientDto.fromEntity(entity);
    }

    public List<PatientDto> toModelList(List<Patient> entities) {
        if (entities == null) return List.of();
        return entities.stream().map(this::toModel).collect(Collectors.toList());
    }

    public List<PatientDto> toModelList(Page<Patient> page) {
        if (page == null) return List.of();
        return page.getContent().stream().map(this::toModel).collect(Collectors.toList());
    }

    public PatientDto toModelSafe(Patient entity) {
        try {
            return toModel(entity);
        } catch (Exception e) {
            return null;
        }
    }

    public long countActive(List<Patient> entities) {
        if (entities == null) return 0;
        return entities.stream().filter(e -> Boolean.TRUE.equals(e.getIsActive())).count();
    }
}
