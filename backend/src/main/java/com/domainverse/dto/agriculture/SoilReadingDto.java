package com.domainverse.dto.agriculture;

import com.domainverse.entity.agriculture.SoilReading;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SoilReadingDto {

    private Long id;
    private Long farmId;
    private LocalDateTime readingDate;
    private Double phLevel;
    private Double nitrogen;
    private Double phosphorus;
    private Double potassium;
    private Double moisture;
    private Double temperature;
    private String notes;
    private Boolean isActive;
    private LocalDateTime createdAt;

    public static SoilReadingDto fromEntity(SoilReading e) {
        if (e == null) return null;
        return SoilReadingDto.builder()
                .id(e.getId()),
                .farmId(e.getFarmId())
                .readingDate(e.getReadingDate())
                .phLevel(e.getPhLevel())
                .nitrogen(e.getNitrogen())
                .phosphorus(e.getPhosphorus())
                .potassium(e.getPotassium())
                .moisture(e.getMoisture())
                .temperature(e.getTemperature())
                .notes(e.getNotes())
                .isActive(e.getIsActive())
                .createdAt(e.getCreatedAt())
                .build();
    }

    public boolean isActiveRecord() {
        return Boolean.TRUE.equals(isActive);
    }

    public String displayLabel() {
        return id != null ? ("#" + id) : "New";
    }

    public boolean hasId() {
        return id != null && id > 0;
    }

}
