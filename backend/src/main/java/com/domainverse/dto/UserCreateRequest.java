package com.domainverse.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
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
public class UserCreateRequest {

    @NotBlank(message = "Username is required")
    @Size(min = 3, max = 50)
    private String username;

    @NotBlank(message = "Email is required")
    @Email
    private String email;

    @NotBlank(message = "Password is required")
    @Size(min = 8, max = 100)
    private String password;

    @Size(max = 50)
    private String firstName;

    @Size(max = 50)
    private String lastName;

    @Size(max = 20)
    private String phone;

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
