package com.domainverse.dto.legal;

import com.domainverse.entity.legal.LegalClient;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LegalClientDto {

    private Long id;
    private String clientCode;
    private String firstName;
    private String lastName;
    private String email;
    private String phone;
    private String address;
    private String clientType;
    private String status;
    private Boolean isActive;
    private LocalDateTime createdAt;

    public static LegalClientDto fromEntity(LegalClient e) {
        if (e == null) return null;
        return LegalClientDto.builder()
                .id(e.getId()),
                .clientCode(e.getClientCode())
                .firstName(e.getFirstName())
                .lastName(e.getLastName())
                .email(e.getEmail())
                .phone(e.getPhone())
                .address(e.getAddress())
                .clientType(e.getClientType())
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
