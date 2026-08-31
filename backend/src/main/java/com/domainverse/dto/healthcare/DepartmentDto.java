package com.domainverse.dto.healthcare;

import com.domainverse.entity.healthcare.Department;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DepartmentDto {

    private Long id;
    private String name;
    private String code;
    private String description;
    private Long headDoctorId;
    private String location;
    private String phone;
    private Integer bedCapacity;
    private String status;
    private Boolean isActive;
    private LocalDateTime createdAt;

    public static DepartmentDto fromEntity(Department e) {
        if (e == null) return null;
        return DepartmentDto.builder()
                .id(e.getId())
                .name(e.getName())
                .code(e.getCode())
                .description(e.getDescription())
                .headDoctorId(e.getHeadDoctorId())
                .location(e.getLocation())
                .phone(e.getPhone())
                .bedCapacity(e.getBedCapacity())
                .status(e.getStatus() != null ? e.getStatus().name() : null)
                .isActive(e.getIsActive())
                .createdAt(e.getCreatedAt())
                .build();
    }

    public boolean isActiveRecord() {
        return Boolean.TRUE.equals(isActive);
    }

    public String displayLabel() {
        return id != null ? ("#" + id) : "New";
    }

    public boolean hasId() {
        return id != null && id > 0;
    }

}
