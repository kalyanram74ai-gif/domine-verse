package com.domainverse.dto.logistics;

import com.domainverse.entity.logistics.Shipment;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ShipmentDto {

    private Long id;
    private String trackingNumber;
    private Long orderId;
    private String senderName;
    private String senderAddress;
    private String receiverName;
    private String receiverAddress;
    private String receiverPhone;
    private BigDecimal weight;
    private String dimensions;
    private String status;
    private String priority;
    private LocalDate estimatedDelivery;
    private LocalDateTime actualDelivery;
    private Long vehicleId;
    private Long driverId;
    private Long warehouseId;
    private BigDecimal shippingCost;
    private String notes;
    private Boolean isActive;
    private LocalDateTime createdAt;

    public static ShipmentDto fromEntity(Shipment e) {
        if (e == null) return null;
        return ShipmentDto.builder()
                .id(e.getId())
                .trackingNumber(e.getTrackingNumber())
                .orderId(e.getOrderId())
                .senderName(e.getSenderName())
                .senderAddress(e.getSenderAddress())
                .receiverName(e.getReceiverName())
                .receiverAddress(e.getReceiverAddress())
                .receiverPhone(e.getReceiverPhone())
                .weight(e.getWeight())
                .dimensions(e.getDimensions())
                .status(e.getStatus() != null ? e.getStatus().name() : null)
                .priority(e.getPriority())
                .estimatedDelivery(e.getEstimatedDelivery())
                .actualDelivery(e.getActualDelivery())
                .vehicleId(e.getVehicleId())
                .driverId(e.getDriverId())
                .warehouseId(e.getWarehouseId())
                .shippingCost(e.getShippingCost())
                .notes(e.getNotes())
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
