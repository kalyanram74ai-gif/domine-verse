package com.domainverse.dto.proptech;

import com.domainverse.entity.proptech.Property;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PropertyDto {

    private Long id;
    private String propertyCode;
    private String title;
    private String propertyType;
    private String address;
    private String city;
    private String state;
    private String zipCode;
    private Integer bedrooms;
    private Integer bathrooms;
    private BigDecimal areaSqft;
    private BigDecimal price;
    private String status;
    private Long ownerId;
    private Boolean isActive;
    private LocalDateTime createdAt;

    public static PropertyDto fromEntity(Property e) {
        if (e == null) return null;
        return PropertyDto.builder()
                .id(e.getId()),
                .propertyCode(e.getPropertyCode())
                .title(e.getTitle())
                .propertyType(e.getPropertyType() != null ? e.getPropertyType().name() : null)
                .address(e.getAddress())
                .city(e.getCity())
                .state(e.getState())
                .zipCode(e.getZipCode())
                .bedrooms(e.getBedrooms())
                .bathrooms(e.getBathrooms())
                .areaSqft(e.getAreaSqft())
                .price(e.getPrice())
                .status(e.getStatus() != null ? e.getStatus().name() : null)
                .ownerId(e.getOwnerId())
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
