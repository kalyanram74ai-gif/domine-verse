package com.domainverse.dto.agriculture;

import com.domainverse.entity.agriculture.Harvest;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class HarvestDto {

    private Long id;
    private Long cropId;
    private Long farmId;
    private LocalDate harvestDate;
    private BigDecimal quantity;
    private String unit;
    private String quality;
    private String storageLocation;
    private String status;
    private Boolean isActive;
    private LocalDateTime createdAt;

    public static HarvestDto fromEntity(Harvest e) {
        if (e == null) return null;
        return HarvestDto.builder()
                .id(e.getId()),
                .cropId(e.getCropId())
                .farmId(e.getFarmId())
                .harvestDate(e.getHarvestDate())
                .quantity(e.getQuantity())
                .unit(e.getUnit())
                .quality(e.getQuality())
                .storageLocation(e.getStorageLocation())
                .status(e.getStatus() != null ? e.getStatus().name() : null)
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
