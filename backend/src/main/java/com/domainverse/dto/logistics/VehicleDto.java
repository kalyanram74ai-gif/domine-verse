package com.domainverse.dto.logistics;

import com.domainverse.entity.logistics.Vehicle;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class VehicleDto {

    private Long id;
    private String vehicleCode;
    private String registrationNumber;
    private String vehicleType;
    private String make;
    private String model;
    private Integer year;
    private BigDecimal capacity;
    private String status;
    private String currentLocation;
    private Long driverId;
    private LocalDate lastMaintenanceDate;
    private Long mileage;
    private Boolean isActive;
    private LocalDateTime createdAt;

    public static VehicleDto fromEntity(Vehicle e) {
        if (e == null) return null;
        return VehicleDto.builder()
                .id(e.getId())
                .vehicleCode(e.getVehicleCode())
                .registrationNumber(e.getRegistrationNumber())
                .vehicleType(e.getVehicleType() != null ? e.getVehicleType().name() : null)
                .make(e.getMake())
                .model(e.getModel())
                .year(e.getYear())
                .capacity(e.getCapacity())
                .status(e.getStatus() != null ? e.getStatus().name() : null)
                .currentLocation(e.getCurrentLocation())
                .driverId(e.getDriverId())
                .lastMaintenanceDate(e.getLastMaintenanceDate())
                .mileage(e.getMileage())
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
