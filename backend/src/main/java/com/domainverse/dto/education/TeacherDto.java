package com.domainverse.dto.education;

import com.domainverse.entity.education.Teacher;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TeacherDto {

    private Long id;
    private String teacherCode;
    private String firstName;
    private String lastName;
    private String email;
    private String phone;
    private String specialization;
    private String department;
    private LocalDate hireDate;
    private String status;
    private String qualification;
    private Boolean isActive;
    private LocalDateTime createdAt;

    public static TeacherDto fromEntity(Teacher e) {
        if (e == null) return null;
        return TeacherDto.builder()
                .id(e.getId())
                .teacherCode(e.getTeacherCode())
                .firstName(e.getFirstName())
                .lastName(e.getLastName())
                .email(e.getEmail())
                .phone(e.getPhone())
                .specialization(e.getSpecialization())
                .department(e.getDepartment())
                .hireDate(e.getHireDate())
                .status(e.getStatus() != null ? e.getStatus().name() : null)
                .qualification(e.getQualification())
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
