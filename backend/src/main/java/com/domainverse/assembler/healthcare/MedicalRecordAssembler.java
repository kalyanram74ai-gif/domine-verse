package com.domainverse.assembler.healthcare;

import com.domainverse.dto.healthcare.MedicalRecordDto;
import com.domainverse.entity.healthcare.MedicalRecord;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Component;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class MedicalRecordAssembler {

    public MedicalRecordDto toModel(MedicalRecord entity) {
        return MedicalRecordDto.fromEntity(entity);
    }

    public List<MedicalRecordDto> toModelList(List<MedicalRecord> entities) {
        if (entities == null) return List.of();
        return entities.stream().map(this::toModel).collect(Collectors.toList());
    }

    public List<MedicalRecordDto> toModelList(Page<MedicalRecord> page) {
        if (page == null) return List.of();
        return page.getContent().stream().map(this::toModel).collect(Collectors.toList());
    }

    public MedicalRecordDto toModelSafe(MedicalRecord entity) {
        try {
            return toModel(entity);
        } catch (Exception e) {
            return null;
        }
    }

    public long countActive(List<MedicalRecord> entities) {
        if (entities == null) return 0;
        return entities.stream().filter(e -> Boolean.TRUE.equals(e.getIsActive())).count();
    }
}
