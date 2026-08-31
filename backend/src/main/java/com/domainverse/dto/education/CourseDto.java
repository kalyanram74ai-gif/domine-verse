package com.domainverse.dto.education;

import com.domainverse.entity.education.Course;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CourseDto {

    private Long id;
    private String courseCode;
    private String name;
    private String description;
    private Integer credits;
    private String department;
    private Long teacherId;
    private Integer maxStudents;
    private String status;
    private LocalDate startDate;
    private LocalDate endDate;
    private Boolean isActive;
    private LocalDateTime createdAt;

    public static CourseDto fromEntity(Course e) {
        if (e == null) return null;
        return CourseDto.builder()
                .id(e.getId())
                .courseCode(e.getCourseCode())
                .name(e.getName())
                .description(e.getDescription())
                .credits(e.getCredits())
                .department(e.getDepartment())
                .teacherId(e.getTeacherId())
                .maxStudents(e.getMaxStudents())
                .status(e.getStatus() != null ? e.getStatus().name() : null)
                .startDate(e.getStartDate())
                .endDate(e.getEndDate())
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
