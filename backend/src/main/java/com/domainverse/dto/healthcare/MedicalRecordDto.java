package com.domainverse.dto.healthcare;

import com.domainverse.entity.healthcare.MedicalRecord;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MedicalRecordDto {

    private Long id;
    private Long patientId;
    private Long doctorId;
    private Long appointmentId;
    private String recordType;
    private String diagnosis;
    private String symptoms;
    private String treatment;
    private String prescriptions;
    private String labResults;
    private String vitalSigns;
    private LocalDateTime recordDate;
    private LocalDate followUpDate;
    private Boolean isActive;
    private LocalDateTime createdAt;

    public static MedicalRecordDto fromEntity(MedicalRecord e) {
        if (e == null) return null;
        return MedicalRecordDto.builder()
                .id(e.getId())
                .patientId(e.getPatientId())
                .doctorId(e.getDoctorId())
                .appointmentId(e.getAppointmentId())
                .recordType(e.getRecordType())
                .diagnosis(e.getDiagnosis())
                .symptoms(e.getSymptoms())
                .treatment(e.getTreatment())
                .prescriptions(e.getPrescriptions())
                .labResults(e.getLabResults())
                .vitalSigns(e.getVitalSigns())
                .recordDate(e.getRecordDate())
                .followUpDate(e.getFollowUpDate())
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
