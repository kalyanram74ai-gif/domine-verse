package com.domainverse.entity.proptech;

import com.domainverse.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Entity
@Table(name = "proptech_propertys")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Property extends BaseEntity {

    @Column(name = "property_code", length = 50)
    private String propertyCode;

    @Column(name = "title", length = 200)
    private String title;

    @Enumerated(EnumType.STRING)
    @Column(name = "property_type", length = 30)
    private PropertyType propertyType;

    @Column(name = "address", length = 500)
    private String address;

    @Column(name = "city", length = 50)
    private String city;

    @Column(name = "state", length = 50)
    private String state;

    @Column(name = "zip_code", length = 20)
    private String zipCode;

    @Column(name = "bedrooms")
    private Integer bedrooms;

    @Column(name = "bathrooms")
    private Integer bathrooms;

    @Column(name = "area_sqft", precision = 19, scale = 4)
    private BigDecimal areaSqft;

    @Column(name = "price", precision = 19, scale = 4)
    private BigDecimal price;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", length = 30)
    private PropertyStatus status;

    @Column(name = "owner_id")
    private Long ownerId;

    public enum PropertyStatus {
        APARTMENT, HOUSE, COMMERCIAL, LAND, VILLA
    }

    public enum PropertyType {
        APARTMENT, HOUSE, COMMERCIAL, LAND, VILLA
    }

}