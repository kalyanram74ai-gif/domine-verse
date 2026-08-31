package com.domainverse.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "domains", indexes = {
        @Index(name = "idx_domain_code", columnList = "code", unique = true)
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Domain extends BaseEntity {

    @Column(name = "name", nullable = false, length = 100)
    private String name;

    @Column(name = "code", nullable = false, unique = true, length = 50)
    private String code;

    @Column(name = "description", length = 500)
    private String description;

    @Column(name = "icon", length = 50)
    private String icon;

    @Column(name = "color", length = 20)
    private String color;

    @Column(name = "display_order")
    private Integer displayOrder = 0;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", length = 20)
    private DomainStatus status = DomainStatus.ACTIVE;

    public enum DomainStatus {
        ACTIVE, INACTIVE, MAINTENANCE, COMING_SOON
    }
}
