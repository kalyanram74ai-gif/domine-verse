package com.domainverse.dto;

import com.domainverse.entity.Role;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Set;
import java.util.stream.Collectors;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RoleDto {

    private Long id;
    private String name;
    private String description;
    private Boolean isSystemRole;
    private Boolean isActive;
    private Set<String> permissions;

    public static RoleDto fromEntity(Role role) {
        if (role == null) return null;
        return RoleDto.builder()
                .id(role.getId())
                .name(role.getName())
                .description(role.getDescription())
                .isSystemRole(role.getIsSystemRole())
                .isActive(role.getIsActive())
                .permissions(role.getPermissions() != null
                        ? role.getPermissions().stream().map(p -> p.getName()).collect(Collectors.toSet())
                        : Set.of())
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
