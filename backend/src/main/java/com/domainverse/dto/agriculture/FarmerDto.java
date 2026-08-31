package com.domainverse.dto.agriculture;

import com.domainverse.entity.agriculture.Farmer;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FarmerDto {

    private Long id;
    private String farmerCode;
    private String firstName;
    private String lastName;
    private String phone;
    private String email;
    private String address;
    private String farmIds;
    private String status;
    private Boolean isActive;
    private LocalDateTime createdAt;

    public static FarmerDto fromEntity(Farmer e) {
        if (e == null) return null;
        return FarmerDto.builder()
                .id(e.getId()),
                .farmerCode(e.getFarmerCode())
                .firstName(e.getFirstName())
                .lastName(e.getLastName())
                .phone(e.getPhone())
                .email(e.getEmail())
                .address(e.getAddress())
                .farmIds(e.getFarmIds())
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
