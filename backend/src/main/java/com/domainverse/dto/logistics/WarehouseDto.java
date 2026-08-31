package com.domainverse.dto.logistics;

import com.domainverse.entity.logistics.Warehouse;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class WarehouseDto {

    private Long id;
    private String warehouseCode;
    private String name;
    private String address;
    private String city;
    private Integer capacity;
    private Integer currentOccupancy;
    private Long managerId;
    private String phone;
    private String status;
    private Boolean isActive;
    private LocalDateTime createdAt;

    public static WarehouseDto fromEntity(Warehouse e) {
        if (e == null) return null;
        return WarehouseDto.builder()
                .id(e.getId())
                .warehouseCode(e.getWarehouseCode())
                .name(e.getName())
                .address(e.getAddress())
                .city(e.getCity())
                .capacity(e.getCapacity())
                .currentOccupancy(e.getCurrentOccupancy())
                .managerId(e.getManagerId())
                .phone(e.getPhone())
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
