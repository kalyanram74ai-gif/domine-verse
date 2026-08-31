package com.domainverse.dto.cybersecurity;

import jakarta.validation.constraints.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SecurityIncidentCreateRequest {

    @NotBlank(message = "Name or code is required")
    @Size(max = 200)
    private String primaryIdentifier;

    @Size(max = 500)
    private String description;

    @Size(max = 100)
    private String category;

    @Size(max = 50)
    private String status;

    private Long relatedId;

    private BigDecimal amount;

    private LocalDate eventDate;

    private LocalDateTime eventDateTime;

    @Size(max = 255)
    private String notes;

    @Email
    private String email;

    @Size(max = 20)
    private String phone;

    private Integer quantity;

    private Boolean flag;

    @Size(max = 100)
    private String type;

    @Size(max = 150)
    private String location;

    private Long userId;

    private Long parentId;

    @Size(max = 100)
    private String externalRef;

    @Size(max = 50)
    private String priority;

    private Long assignedTo;

    private Long createdByUserId;

    @Size(max = 30)
    private String channel;

    private java.math.BigDecimal secondaryAmount;

    @Size(max = 100)
    private String tags;

    private Boolean notifyUser;

    @Size(max = 255)
    private String metadata;

}
