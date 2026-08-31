package com.domainverse.dto;

import com.domainverse.entity.Permission;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PermissionDto {

    private Long id;
    private String name;
    private String description;
    private String resource;
    private String action;
    private String permissionType;
    private Boolean isActive;

    public static PermissionDto fromEntity(Permission permission) {
        if (permission == null) return null;
        return PermissionDto.builder()
                .id(permission.getId())
                .name(permission.getName())
                .description(permission.getDescription())
                .resource(permission.getResource())
                .action(permission.getAction())
                .permissionType(permission.getPermissionType() != null ? permission.getPermissionType().name() : null)
                .isActive(permission.getIsActive())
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
