package com.domainverse.entity.healthcare;

import com.domainverse.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "healthcare_prescriptions", indexes = {
        @Index(name = "idx_healthcare_prescription_id", columnList = "id")
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Prescription extends BaseEntity {

    @Column(name = "patient_id")
    private Long patientId;

    @Column(name = "doctor_id")
    private Long doctorId;

    @Column(name = "medical_record_id")
    private Long medicalRecordId;

    @Column(name = "prescription_code", length = 50)
    private String prescriptionCode;

    @Column(name = "medications", columnDefinition = "TEXT")
    private String medications;

    @Column(name = "dosage", length = 500)
    private String dosage;

    @Column(name = "duration", length = 100)
    private String duration;

    @Column(name = "instructions", columnDefinition = "TEXT")
    private String instructions;

    @Column(name = "prescribed_date")
    private LocalDate prescribedDate;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", length = 30)
    private PrescriptionStatus status;

    public enum PrescriptionStatus {
        ACTIVE, COMPLETED, CANCELLED, EXPIRED
    }

}