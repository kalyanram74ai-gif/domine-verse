package com.domainverse.entity.education;

import com.domainverse.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@Entity
@Table(name = "education_marks", indexes = {
        @Index(name = "idx_education_mark_id", columnList = "id")
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Mark extends BaseEntity {

    @Column(name = "student_id")
    private Long studentId;

    @Column(name = "exam_id")
    private Long examId;

    @Column(name = "course_id")
    private Long courseId;

    @Column(name = "marks_obtained", precision = 19, scale = 4)
    private BigDecimal marksObtained;

    @Column(name = "total_marks", precision = 19, scale = 4)
    private BigDecimal totalMarks;

    @Column(name = "grade", length = 5)
    private String grade;

    @Column(name = "remarks", length = 255)
    private String remarks;

}