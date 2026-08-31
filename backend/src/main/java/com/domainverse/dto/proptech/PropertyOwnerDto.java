package com.domainverse.dto.proptech;

import com.domainverse.entity.proptech.PropertyOwner;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PropertyOwnerDto {

    private Long id;
    private String ownerCode;
    private String firstName;
    private String lastName;
    private String email;
    private String phone;
    private String address;
    private String status;
    private Boolean isActive;
    private LocalDateTime createdAt;

    public static PropertyOwnerDto fromEntity(PropertyOwner e) {
        if (e == null) return null;
        return PropertyOwnerDto.builder()
                .id(e.getId()),
                .ownerCode(e.getOwnerCode())
                .firstName(e.getFirstName())
                .lastName(e.getLastName())
                .email(e.getEmail())
                .phone(e.getPhone())
                .address(e.getAddress())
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
