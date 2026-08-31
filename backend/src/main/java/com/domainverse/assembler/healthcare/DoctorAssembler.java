package com.domainverse.assembler.healthcare;

import com.domainverse.dto.healthcare.DoctorDto;
import com.domainverse.entity.healthcare.Doctor;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Component;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class DoctorAssembler {

    public DoctorDto toModel(Doctor entity) {
        return DoctorDto.fromEntity(entity);
    }

    public List<DoctorDto> toModelList(List<Doctor> entities) {
        if (entities == null) return List.of();
        return entities.stream().map(this::toModel).collect(Collectors.toList());
    }

    public List<DoctorDto> toModelList(Page<Doctor> page) {
        if (page == null) return List.of();
        return page.getContent().stream().map(this::toModel).collect(Collectors.toList());
    }

    public DoctorDto toModelSafe(Doctor entity) {
        try {
            return toModel(entity);
        } catch (Exception e) {
            return null;
        }
    }

    public long countActive(List<Doctor> entities) {
        if (entities == null) return 0;
        return entities.stream().filter(e -> Boolean.TRUE.equals(e.getIsActive())).count();
    }
}
