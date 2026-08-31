package com.domainverse.entity.logistics;

import com.domainverse.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "logistics_shipments", indexes = {
        @Index(name = "idx_logistics_shipment_id", columnList = "id")
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Shipment extends BaseEntity {

    @Column(name = "tracking_number", length = 50)
    private String trackingNumber;

    @Column(name = "order_id")
    private Long orderId;

    @Column(name = "sender_name", length = 150)
    private String senderName;

    @Column(name = "sender_address", length = 500)
    private String senderAddress;

    @Column(name = "receiver_name", length = 150)
    private String receiverName;

    @Column(name = "receiver_address", length = 500)
    private String receiverAddress;

    @Column(name = "receiver_phone", length = 20)
    private String receiverPhone;

    @Column(name = "weight", precision = 19, scale = 4)
    private BigDecimal weight;

    @Column(name = "dimensions", length = 50)
    private String dimensions;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", length = 30)
    private ShipmentStatus status;

    @Column(name = "priority", length = 20)
    private String priority;

    @Column(name = "estimated_delivery")
    private LocalDate estimatedDelivery;

    @Column(name = "actual_delivery")
    private LocalDateTime actualDelivery;

    @Column(name = "vehicle_id")
    private Long vehicleId;

    @Column(name = "driver_id")
    private Long driverId;

    @Column(name = "warehouse_id")
    private Long warehouseId;

    @Column(name = "shipping_cost", precision = 19, scale = 4)
    private BigDecimal shippingCost;

    @Column(name = "notes", length = 500)
    private String notes;

    public enum ShipmentStatus {
        PENDING, PROCESSING, IN_TRANSIT, OUT_FOR_DELIVERY, DELIVERED, CANCELLED, RETURNED
    }

}