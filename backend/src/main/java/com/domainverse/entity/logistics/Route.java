package com.domainverse.entity.logistics;

import com.domainverse.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@Entity
@Table(name = "logistics_routes", indexes = {
        @Index(name = "idx_logistics_route_id", columnList = "id")
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Route extends BaseEntity {

    @Column(name = "route_code", length = 50)
    private String routeCode;

    @Column(name = "name", length = 100)
    private String name;

    @Column(name = "origin", length = 150)
    private String origin;

    @Column(name = "destination", length = 150)
    private String destination;

    @Column(name = "distance_km", precision = 19, scale = 4)
    private BigDecimal distanceKm;

    @Column(name = "estimated_hours")
    private Double estimatedHours;

    @Column(name = "waypoints", columnDefinition = "TEXT")
    private String waypoints;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", length = 30)
    private RouteStatus status;

    public enum RouteStatus {
        ACTIVE, INACTIVE, OPTIMIZING
    }

}