package com.domainverse.entity.logistics;

import com.domainverse.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "logistics_warehouses", indexes = {
        @Index(name = "idx_logistics_warehouse_id", columnList = "id")
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Warehouse extends BaseEntity {

    @Column(name = "warehouse_code", length = 50)
    private String warehouseCode;

    @Column(name = "name", length = 100)
    private String name;

    @Column(name = "address", length = 500)
    private String address;

    @Column(name = "city", length = 50)
    private String city;

    @Column(name = "capacity")
    private Integer capacity;

    @Column(name = "current_occupancy")
    private Integer currentOccupancy;

    @Column(name = "manager_id")
    private Long managerId;

    @Column(name = "phone", length = 20)
    private String phone;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", length = 30)
    private WarehouseStatus status;

    public enum WarehouseStatus {
        ACTIVE, INACTIVE, FULL, MAINTENANCE
    }

}