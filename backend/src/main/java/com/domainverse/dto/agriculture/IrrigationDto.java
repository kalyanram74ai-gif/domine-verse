package com.domainverse.dto.agriculture;

import com.domainverse.entity.agriculture.Irrigation;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class IrrigationDto {

    private Long id;
    private Long farmId;
    private Long cropId;
    private LocalDate scheduleDate;
    private BigDecimal waterAmountLiters;
    private String method;
    private String status;
    private Integer durationMinutes;
    private Boolean isActive;
    private LocalDateTime createdAt;

    public static IrrigationDto fromEntity(Irrigation e) {
        if (e == null) return null;
        return IrrigationDto.builder()
                .id(e.getId()),
                .farmId(e.getFarmId())
                .cropId(e.getCropId())
                .scheduleDate(e.getScheduleDate())
                .waterAmountLiters(e.getWaterAmountLiters())
                .method(e.getMethod())
                .status(e.getStatus() != null ? e.getStatus().name() : null)
                .durationMinutes(e.getDurationMinutes())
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
