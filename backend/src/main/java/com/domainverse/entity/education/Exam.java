package com.domainverse.entity.education;

import com.domainverse.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table(name = "education_exams", indexes = {
        @Index(name = "idx_education_exam_id", columnList = "id")
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Exam extends BaseEntity {

    @Column(name = "exam_code", length = 50)
    private String examCode;

    @Column(name = "name", length = 150)
    private String name;

    @Column(name = "course_id")
    private Long courseId;

    @Column(name = "exam_date")
    private LocalDate examDate;

    @Column(name = "start_time")
    private LocalTime startTime;

    @Column(name = "duration_minutes")
    private Integer durationMinutes;

    @Column(name = "total_marks", precision = 19, scale = 4)
    private BigDecimal totalMarks;

    @Column(name = "exam_type", length = 30)
    private String examType;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", length = 30)
    private ExamStatus status;

    public enum ExamStatus {
        SCHEDULED, IN_PROGRESS, COMPLETED, CANCELLED
    }

}