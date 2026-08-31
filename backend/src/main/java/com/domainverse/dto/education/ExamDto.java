package com.domainverse.dto.education;

import com.domainverse.entity.education.Exam;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ExamDto {

    private Long id;
    private String examCode;
    private String name;
    private Long courseId;
    private LocalDate examDate;
    private LocalTime startTime;
    private Integer durationMinutes;
    private BigDecimal totalMarks;
    private String examType;
    private String status;
    private Boolean isActive;
    private LocalDateTime createdAt;

    public static ExamDto fromEntity(Exam e) {
        if (e == null) return null;
        return ExamDto.builder()
                .id(e.getId())
                .examCode(e.getExamCode())
                .name(e.getName())
                .courseId(e.getCourseId())
                .examDate(e.getExamDate())
                .startTime(e.getStartTime())
                .durationMinutes(e.getDurationMinutes())
                .totalMarks(e.getTotalMarks())
                .examType(e.getExamType())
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
