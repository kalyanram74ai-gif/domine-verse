package com.domainverse.dto.agriculture;

import com.domainverse.entity.agriculture.Farm;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FarmDto {

    private Long id;
    private String farmCode;
    private String name;
    private Long ownerId;
    private String location;
    private BigDecimal sizeHectares;
    private String soilType;
    private String status;
    private Boolean isActive;
    private LocalDateTime createdAt;

    public static FarmDto fromEntity(Farm e) {
        if (e == null) return null;
        return FarmDto.builder()
                .id(e.getId()),
                .farmCode(e.getFarmCode())
                .name(e.getName())
                .ownerId(e.getOwnerId())
                .location(e.getLocation())
                .sizeHectares(e.getSizeHectares())
                .soilType(e.getSoilType())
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
