package com.domainverse.dto.healthcare;

import com.domainverse.entity.healthcare.LabReport;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LabReportDto {

    private Long id;
    private Long patientId;
    private Long doctorId;
    private String reportCode;
    private String testName;
    private String testCategory;
    private String results;
    private String normalRange;
    private String status;
    private LocalDateTime orderedDate;
    private LocalDateTime completedDate;
    private String technicianNotes;
    private Boolean isActive;
    private LocalDateTime createdAt;

    public static LabReportDto fromEntity(LabReport e) {
        if (e == null) return null;
        return LabReportDto.builder()
                .id(e.getId())
                .patientId(e.getPatientId())
                .doctorId(e.getDoctorId())
                .reportCode(e.getReportCode())
                .testName(e.getTestName())
                .testCategory(e.getTestCategory())
                .results(e.getResults())
                .normalRange(e.getNormalRange())
                .status(e.getStatus() != null ? e.getStatus().name() : null)
                .orderedDate(e.getOrderedDate())
                .completedDate(e.getCompletedDate())
                .technicianNotes(e.getTechnicianNotes())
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
