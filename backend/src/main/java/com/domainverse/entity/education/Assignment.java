package com.domainverse.entity.education;

import com.domainverse.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "education_assignments", indexes = {
        @Index(name = "idx_education_assignment_id", columnList = "id")
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Assignment extends BaseEntity {

    @Column(name = "assignment_code", length = 50)
    private String assignmentCode;

    @Column(name = "title", length = 200)
    private String title;

    @Column(name = "description", columnDefinition = "TEXT")
    private String description;

    @Column(name = "course_id")
    private Long courseId;

    @Column(name = "teacher_id")
    private Long teacherId;

    @Column(name = "due_date")
    private LocalDateTime dueDate;

    @Column(name = "max_marks", precision = 19, scale = 4)
    private BigDecimal maxMarks;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", length = 30)
    private AssignmentStatus status;

    public enum AssignmentStatus {
        DRAFT, PUBLISHED, CLOSED, GRADED
    }

}