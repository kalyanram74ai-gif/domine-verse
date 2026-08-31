package com.domainverse.entity.education;

import com.domainverse.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "education_attendances", indexes = {
        @Index(name = "idx_education_attendance_id", columnList = "id")
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Attendance extends BaseEntity {

    @Column(name = "student_id")
    private Long studentId;

    @Column(name = "course_id")
    private Long courseId;

    @Column(name = "attendance_date")
    private LocalDate attendanceDate;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", length = 30)
    private AttendanceStatus status;

    @Column(name = "remarks", length = 255)
    private String remarks;

    @Column(name = "marked_by")
    private Long markedBy;

    public enum AttendanceStatus {
        PRESENT, ABSENT, LATE, EXCUSED
    }

}