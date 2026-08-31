package com.domainverse.dto.education;

import com.domainverse.entity.education.Subject;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SubjectDto {

    private Long id;
    private String subjectCode;
    private String name;
    private String description;
    private Long courseId;
    private Integer credits;
    private Boolean isActive;
    private LocalDateTime createdAt;

    public static SubjectDto fromEntity(Subject e) {
        if (e == null) return null;
        return SubjectDto.builder()
                .id(e.getId())
                .subjectCode(e.getSubjectCode())
                .name(e.getName())
                .description(e.getDescription())
                .courseId(e.getCourseId())
                .credits(e.getCredits())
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
