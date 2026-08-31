package com.domainverse.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Set;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserUpdateRequest {

    @Email
    private String email;

    @Size(max = 50)
    private String firstName;

    @Size(max = 50)
    private String lastName;

    @Size(max = 20)
    private String phone;

    private String status;

    private Boolean isActive;

    private Set<String> roleNames;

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
