package com.domainverse.dto.legal;

import com.domainverse.entity.legal.Lawyer;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LawyerDto {

    private Long id;
    private String lawyerCode;
    private String firstName;
    private String lastName;
    private String email;
    private String phone;
    private String specialization;
    private String barNumber;
    private String status;
    private Integer yearsExperience;
    private Boolean isActive;
    private LocalDateTime createdAt;

    public static LawyerDto fromEntity(Lawyer e) {
        if (e == null) return null;
        return LawyerDto.builder()
                .id(e.getId()),
                .lawyerCode(e.getLawyerCode())
                .firstName(e.getFirstName())
                .lastName(e.getLastName())
                .email(e.getEmail())
                .phone(e.getPhone())
                .specialization(e.getSpecialization())
                .barNumber(e.getBarNumber())
                .status(e.getStatus() != null ? e.getStatus().name() : null)
                .yearsExperience(e.getYearsExperience())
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
