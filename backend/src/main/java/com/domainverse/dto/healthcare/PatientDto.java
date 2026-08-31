package com.domainverse.dto.healthcare;

import com.domainverse.entity.healthcare.Patient;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PatientDto {

    private Long id;
    private String patientCode;
    private String firstName;
    private String lastName;
    private LocalDate dateOfBirth;
    private String gender;
    private String phone;
    private String email;
    private String address;
    private String bloodGroup;
    private String emergencyContact;
    private String emergencyPhone;
    private String medicalHistory;
    private String allergies;
    private String insuranceNumber;
    private String status;
    private Boolean isActive;
    private LocalDateTime createdAt;

    public static PatientDto fromEntity(Patient e) {
        if (e == null) return null;
        return PatientDto.builder()
                .id(e.getId())
                .patientCode(e.getPatientCode())
                .firstName(e.getFirstName())
                .lastName(e.getLastName())
                .dateOfBirth(e.getDateOfBirth())
                .gender(e.getGender())
                .phone(e.getPhone())
                .email(e.getEmail())
                .address(e.getAddress())
                .bloodGroup(e.getBloodGroup())
                .emergencyContact(e.getEmergencyContact())
                .emergencyPhone(e.getEmergencyPhone())
                .medicalHistory(e.getMedicalHistory())
                .allergies(e.getAllergies())
                .insuranceNumber(e.getInsuranceNumber())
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
