package com.domainverse.assembler.healthcare;

import com.domainverse.dto.healthcare.AppointmentDto;
import com.domainverse.entity.healthcare.Appointment;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Component;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class AppointmentAssembler {

    public AppointmentDto toModel(Appointment entity) {
        return AppointmentDto.fromEntity(entity);
    }

    public List<AppointmentDto> toModelList(List<Appointment> entities) {
        if (entities == null) return List.of();
        return entities.stream().map(this::toModel).collect(Collectors.toList());
    }

    public List<AppointmentDto> toModelList(Page<Appointment> page) {
        if (page == null) return List.of();
        return page.getContent().stream().map(this::toModel).collect(Collectors.toList());
    }

    public AppointmentDto toModelSafe(Appointment entity) {
        try {
            return toModel(entity);
        } catch (Exception e) {
            return null;
        }
    }

    public long countActive(List<Appointment> entities) {
        if (entities == null) return 0;
        return entities.stream().filter(e -> Boolean.TRUE.equals(e.getIsActive())).count();
    }
}
