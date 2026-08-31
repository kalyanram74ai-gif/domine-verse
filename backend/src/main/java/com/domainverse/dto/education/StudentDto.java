package com.domainverse.dto.education;

import com.domainverse.entity.education.Student;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class StudentDto {

    private Long id;
    private String studentCode;
    private String firstName;
    private String lastName;
    private LocalDate dateOfBirth;
    private String gender;
    private String email;
    private String phone;
    private String address;
    private LocalDate enrollmentDate;
    private String status;
    private Long classId;
    private String guardianName;
    private String guardianPhone;
    private Boolean isActive;
    private LocalDateTime createdAt;

    public static StudentDto fromEntity(Student e) {
        if (e == null) return null;
        return StudentDto.builder()
                .id(e.getId())
                .studentCode(e.getStudentCode())
                .firstName(e.getFirstName())
                .lastName(e.getLastName())
                .dateOfBirth(e.getDateOfBirth())
                .gender(e.getGender())
                .email(e.getEmail())
                .phone(e.getPhone())
                .address(e.getAddress())
                .enrollmentDate(e.getEnrollmentDate())
                .status(e.getStatus() != null ? e.getStatus().name() : null)
                .classId(e.getClassId())
                .guardianName(e.getGuardianName())
                .guardianPhone(e.getGuardianPhone())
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
