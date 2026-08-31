package com.domainverse.dto.agriculture;

import com.domainverse.entity.agriculture.Crop;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CropDto {

    private Long id;
    private String cropCode;
    private String name;
    private Long farmId;
    private String variety;
    private LocalDate plantationDate;
    private LocalDate expectedHarvestDate;
    private LocalDate actualHarvestDate;
    private String status;
    private BigDecimal areaHectares;
    private BigDecimal yieldExpected;
    private BigDecimal yieldActual;
    private Boolean isActive;
    private LocalDateTime createdAt;

    public static CropDto fromEntity(Crop e) {
        if (e == null) return null;
        return CropDto.builder()
                .id(e.getId()),
                .cropCode(e.getCropCode())
                .name(e.getName())
                .farmId(e.getFarmId())
                .variety(e.getVariety())
                .plantationDate(e.getPlantationDate())
                .expectedHarvestDate(e.getExpectedHarvestDate())
                .actualHarvestDate(e.getActualHarvestDate())
                .status(e.getStatus() != null ? e.getStatus().name() : null)
                .areaHectares(e.getAreaHectares())
                .yieldExpected(e.getYieldExpected())
                .yieldActual(e.getYieldActual())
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
