package com.domainverse.dto.logistics;

import com.domainverse.entity.logistics.Driver;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DriverDto {

    private Long id;
    private String driverCode;
    private String firstName;
    private String lastName;
    private String licenseNumber;
    private String phone;
    private String email;
    private String status;
    private Long vehicleId;
    private Double rating;
    private Integer totalDeliveries;
    private Boolean isActive;
    private LocalDateTime createdAt;

    public static DriverDto fromEntity(Driver e) {
        if (e == null) return null;
        return DriverDto.builder()
                .id(e.getId())
                .driverCode(e.getDriverCode())
                .firstName(e.getFirstName())
                .lastName(e.getLastName())
                .licenseNumber(e.getLicenseNumber())
                .phone(e.getPhone())
                .email(e.getEmail())
                .status(e.getStatus() != null ? e.getStatus().name() : null)
                .vehicleId(e.getVehicleId())
                .rating(e.getRating())
                .totalDeliveries(e.getTotalDeliveries())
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
