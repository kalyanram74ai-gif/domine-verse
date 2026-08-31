package com.domainverse.entity.legal;

import com.domainverse.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Entity
@Table(name = "legal_legaltasks")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LegalTask extends BaseEntity {

    @Column(name = "case_id")
    private Long caseId;

    @Column(name = "title", length = 200)
    private String title;

    @Column(name = "description", columnDefinition = "TEXT")
    private String description;

    @Column(name = "assigned_to")
    private Long assignedTo;

    @Column(name = "due_date")
    private LocalDate dueDate;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", length = 30)
    private TaskStatus status;

    @Column(name = "priority", length = 20)
    private String priority;

    public enum TaskStatus {
        TODO, IN_PROGRESS, DONE, CANCELLED
    }

}