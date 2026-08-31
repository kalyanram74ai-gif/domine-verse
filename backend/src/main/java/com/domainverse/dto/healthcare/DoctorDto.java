package com.domainverse.dto.healthcare;

import com.domainverse.entity.healthcare.Doctor;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DoctorDto {

    private Long id;
    private String doctorCode;
    private String firstName;
    private String lastName;
    private String specialization;
    private String department;
    private String phone;
    private String email;
    private String licenseNumber;
    private Integer yearsOfExperience;
    private BigDecimal consultationFee;
    private String availabilityStatus;
    private String bio;
    private Boolean isActive;
    private LocalDateTime createdAt;

    public static DoctorDto fromEntity(Doctor e) {
        if (e == null) return null;
        return DoctorDto.builder()
                .id(e.getId())
                .doctorCode(e.getDoctorCode())
                .firstName(e.getFirstName())
                .lastName(e.getLastName())
                .specialization(e.getSpecialization())
                .department(e.getDepartment())
                .phone(e.getPhone())
                .email(e.getEmail())
                .licenseNumber(e.getLicenseNumber())
                .yearsOfExperience(e.getYearsOfExperience())
                .consultationFee(e.getConsultationFee())
                .availabilityStatus(e.getAvailabilityStatus() != null ? e.getAvailabilityStatus().name() : null)
                .bio(e.getBio())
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
