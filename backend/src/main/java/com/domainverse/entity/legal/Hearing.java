package com.domainverse.entity.legal;

import com.domainverse.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Entity
@Table(name = "legal_hearings")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Hearing extends BaseEntity {

    @Column(name = "case_id")
    private Long caseId;

    @Column(name = "hearing_date")
    private LocalDateTime hearingDate;

    @Column(name = "court_room", length = 50)
    private String courtRoom;

    @Column(name = "judge_name", length = 100)
    private String judgeName;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", length = 30)
    private HearingStatus status;

    @Column(name = "notes", columnDefinition = "TEXT")
    private String notes;

    @Column(name = "outcome", length = 500)
    private String outcome;

    public enum HearingStatus {
        SCHEDULED, COMPLETED, POSTPONED, CANCELLED
    }

}