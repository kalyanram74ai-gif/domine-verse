package com.domainverse.dto.education;

import com.domainverse.entity.education.Mark;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MarkDto {

    private Long id;
    private Long studentId;
    private Long examId;
    private Long courseId;
    private BigDecimal marksObtained;
    private BigDecimal totalMarks;
    private String grade;
    private String remarks;
    private Boolean isActive;
    private LocalDateTime createdAt;

    public static MarkDto fromEntity(Mark e) {
        if (e == null) return null;
        return MarkDto.builder()
                .id(e.getId())
                .studentId(e.getStudentId())
                .examId(e.getExamId())
                .courseId(e.getCourseId())
                .marksObtained(e.getMarksObtained())
                .totalMarks(e.getTotalMarks())
                .grade(e.getGrade())
                .remarks(e.getRemarks())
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
