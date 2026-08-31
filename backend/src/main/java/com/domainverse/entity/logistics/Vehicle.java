package com.domainverse.entity.logistics;

import com.domainverse.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "logistics_vehicles", indexes = {
        @Index(name = "idx_logistics_vehicle_id", columnList = "id")
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Vehicle extends BaseEntity {

    @Column(name = "vehicle_code", length = 50)
    private String vehicleCode;

    @Column(name = "registration_number", length = 30)
    private String registrationNumber;

    @Enumerated(EnumType.STRING)
    @Column(name = "vehicle_type", length = 30)
    private VehicleType vehicleType;

    @Column(name = "make", length = 50)
    private String make;

    @Column(name = "model", length = 50)
    private String model;

    @Column(name = "year")
    private Integer year;

    @Column(name = "capacity", precision = 19, scale = 4)
    private BigDecimal capacity;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", length = 30)
    private VehicleStatus status;

    @Column(name = "current_location", length = 150)
    private String currentLocation;

    @Column(name = "driver_id")
    private Long driverId;

    @Column(name = "last_maintenance_date")
    private LocalDate lastMaintenanceDate;

    @Column(name = "mileage")
    private Long mileage;

    public enum VehicleStatus {
        TRUCK, VAN, BIKE, CAR, CONTAINER, SHIP, PLANE
    }

    public enum VehicleType {
        TRUCK, VAN, BIKE, CAR, CONTAINER, SHIP, PLANE
    }

}