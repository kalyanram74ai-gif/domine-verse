package com.domainverse.dto.education;

import com.domainverse.entity.education.Assignment;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AssignmentDto {

    private Long id;
    private String assignmentCode;
    private String title;
    private String description;
    private Long courseId;
    private Long teacherId;
    private LocalDateTime dueDate;
    private BigDecimal maxMarks;
    private String status;
    private Boolean isActive;
    private LocalDateTime createdAt;

    public static AssignmentDto fromEntity(Assignment e) {
        if (e == null) return null;
        return AssignmentDto.builder()
                .id(e.getId())
                .assignmentCode(e.getAssignmentCode())
                .title(e.getTitle())
                .description(e.getDescription())
                .courseId(e.getCourseId())
                .teacherId(e.getTeacherId())
                .dueDate(e.getDueDate())
                .maxMarks(e.getMaxMarks())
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
