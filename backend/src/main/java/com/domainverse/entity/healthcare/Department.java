package com.domainverse.entity.healthcare;

import com.domainverse.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "healthcare_departments", indexes = {
        @Index(name = "idx_healthcare_department_id", columnList = "id")
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Department extends BaseEntity {

    @Column(name = "name", length = 100)
    private String name;

    @Column(name = "code", length = 30)
    private String code;

    @Column(name = "description", length = 500)
    private String description;

    @Column(name = "head_doctor_id")
    private Long headDoctorId;

    @Column(name = "location", length = 100)
    private String location;

    @Column(name = "phone", length = 20)
    private String phone;

    @Column(name = "bed_capacity")
    private Integer bedCapacity;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", length = 30)
    private DepartmentStatus status;

    public enum DepartmentStatus {
        ACTIVE, INACTIVE, MAINTENANCE
    }

}