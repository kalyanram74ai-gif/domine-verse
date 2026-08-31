package com.domainverse.entity.education;

import com.domainverse.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "education_subjects", indexes = {
        @Index(name = "idx_education_subject_id", columnList = "id")
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Subject extends BaseEntity {

    @Column(name = "subject_code", length = 50)
    private String subjectCode;

    @Column(name = "name", length = 100)
    private String name;

    @Column(name = "description", length = 500)
    private String description;

    @Column(name = "course_id")
    private Long courseId;

    @Column(name = "credits")
    private Integer credits;

}