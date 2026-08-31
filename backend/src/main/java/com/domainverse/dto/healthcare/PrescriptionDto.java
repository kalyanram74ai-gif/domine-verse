package com.domainverse.dto.healthcare;

import com.domainverse.entity.healthcare.Prescription;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PrescriptionDto {

    private Long id;
    private Long patientId;
    private Long doctorId;
    private Long medicalRecordId;
    private String prescriptionCode;
    private String medications;
    private String dosage;
    private String duration;
    private String instructions;
    private LocalDate prescribedDate;
    private String status;
    private Boolean isActive;
    private LocalDateTime createdAt;

    public static PrescriptionDto fromEntity(Prescription e) {
        if (e == null) return null;
        return PrescriptionDto.builder()
                .id(e.getId())
                .patientId(e.getPatientId())
                .doctorId(e.getDoctorId())
                .medicalRecordId(e.getMedicalRecordId())
                .prescriptionCode(e.getPrescriptionCode())
                .medications(e.getMedications())
                .dosage(e.getDosage())
                .duration(e.getDuration())
                .instructions(e.getInstructions())
                .prescribedDate(e.getPrescribedDate())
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
