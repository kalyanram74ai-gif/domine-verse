package com.domainverse.entity.healthcare;

import com.domainverse.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "healthcare_labreports", indexes = {
        @Index(name = "idx_healthcare_labreport_id", columnList = "id")
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LabReport extends BaseEntity {

    @Column(name = "patient_id")
    private Long patientId;

    @Column(name = "doctor_id")
    private Long doctorId;

    @Column(name = "report_code", length = 50)
    private String reportCode;

    @Column(name = "test_name", length = 150)
    private String testName;

    @Column(name = "test_category", length = 50)
    private String testCategory;

    @Column(name = "results", columnDefinition = "TEXT")
    private String results;

    @Column(name = "normal_range", length = 100)
    private String normalRange;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", length = 30)
    private LabStatus status;

    @Column(name = "ordered_date")
    private LocalDateTime orderedDate;

    @Column(name = "completed_date")
    private LocalDateTime completedDate;

    @Column(name = "technician_notes", length = 500)
    private String technicianNotes;

    public enum LabStatus {
        ORDERED, IN_PROGRESS, COMPLETED, CANCELLED
    }

}