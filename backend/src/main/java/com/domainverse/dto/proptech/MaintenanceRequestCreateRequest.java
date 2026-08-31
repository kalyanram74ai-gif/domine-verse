package com.domainverse.dto.proptech;

import jakarta.validation.constraints.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MaintenanceRequestCreateRequest {

    @NotBlank(message = "Primary identifier is required")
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

    private String externalRef;
    private String priority;
    private Long assignedTo;
    private String channel;
    private String tags;
    private Boolean notifyUser;
}
