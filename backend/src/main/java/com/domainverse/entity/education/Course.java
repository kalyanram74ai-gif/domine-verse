package com.domainverse.entity.education;

import com.domainverse.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "education_courses", indexes = {
        @Index(name = "idx_education_course_id", columnList = "id")
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Course extends BaseEntity {

    @Column(name = "course_code", length = 50)
    private String courseCode;

    @Column(name = "name", length = 150)
    private String name;

    @Column(name = "description", columnDefinition = "TEXT")
    private String description;

    @Column(name = "credits")
    private Integer credits;

    @Column(name = "department", length = 100)
    private String department;

    @Column(name = "teacher_id")
    private Long teacherId;

    @Column(name = "max_students")
    private Integer maxStudents;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", length = 30)
    private CourseStatus status;

    @Column(name = "start_date")
    private LocalDate startDate;

    @Column(name = "end_date")
    private LocalDate endDate;

    public enum CourseStatus {
        OPEN, CLOSED, IN_PROGRESS, COMPLETED, CANCELLED
    }

}