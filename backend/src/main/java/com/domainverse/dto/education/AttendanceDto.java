package com.domainverse.dto.education;

import com.domainverse.entity.education.Attendance;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AttendanceDto {

    private Long id;
    private Long studentId;
    private Long courseId;
    private LocalDate attendanceDate;
    private String status;
    private String remarks;
    private Long markedBy;
    private Boolean isActive;
    private LocalDateTime createdAt;

    public static AttendanceDto fromEntity(Attendance e) {
        if (e == null) return null;
        return AttendanceDto.builder()
                .id(e.getId())
                .studentId(e.getStudentId())
                .courseId(e.getCourseId())
                .attendanceDate(e.getAttendanceDate())
                .status(e.getStatus() != null ? e.getStatus().name() : null)
                .remarks(e.getRemarks())
                .markedBy(e.getMarkedBy())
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
