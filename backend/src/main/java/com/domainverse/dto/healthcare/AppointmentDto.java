package com.domainverse.dto.healthcare;

import com.domainverse.entity.healthcare.Appointment;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AppointmentDto {

    private Long id;
    private String appointmentCode;
    private Long patientId;
    private Long doctorId;
    private Long departmentId;
    private LocalDate appointmentDate;
    private LocalTime appointmentTime;
    private Integer durationMinutes;
    private String reason;
    private String status;
    private String notes;
    private String cancellationReason;
    private Boolean isActive;
    private LocalDateTime createdAt;

    public static AppointmentDto fromEntity(Appointment e) {
        if (e == null) return null;
        return AppointmentDto.builder()
                .id(e.getId())
                .appointmentCode(e.getAppointmentCode())
                .patientId(e.getPatientId())
                .doctorId(e.getDoctorId())
                .departmentId(e.getDepartmentId())
                .appointmentDate(e.getAppointmentDate())
                .appointmentTime(e.getAppointmentTime())
                .durationMinutes(e.getDurationMinutes())
                .reason(e.getReason())
                .status(e.getStatus() != null ? e.getStatus().name() : null)
                .notes(e.getNotes())
                .cancellationReason(e.getCancellationReason())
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
