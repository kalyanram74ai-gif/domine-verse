package com.domainverse.dto.logistics;

import com.domainverse.entity.logistics.Route;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RouteDto {

    private Long id;
    private String routeCode;
    private String name;
    private String origin;
    private String destination;
    private BigDecimal distanceKm;
    private Double estimatedHours;
    private String waypoints;
    private String status;
    private Boolean isActive;
    private LocalDateTime createdAt;

    public static RouteDto fromEntity(Route e) {
        if (e == null) return null;
        return RouteDto.builder()
                .id(e.getId())
                .routeCode(e.getRouteCode())
                .name(e.getName())
                .origin(e.getOrigin())
                .destination(e.getDestination())
                .distanceKm(e.getDistanceKm())
                .estimatedHours(e.getEstimatedHours())
                .waypoints(e.getWaypoints())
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
