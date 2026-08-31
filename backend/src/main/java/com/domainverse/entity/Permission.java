package com.domainverse.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "permissions", indexes = {
        @Index(name = "idx_permission_name", columnList = "name", unique = true)
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Permission extends BaseEntity {

    @Column(name = "name", nullable = false, unique = true, length = 100)
    private String name;

    @Column(name = "description", length = 255)
    private String description;

    @Column(name = "resource", length = 100)
    private String resource;

    @Column(name = "action", length = 50)
    private String action;

    @Enumerated(EnumType.STRING)
    @Column(name = "permission_type", length = 30)
    private PermissionType permissionType;

    public enum PermissionType {
        CREATE, READ, UPDATE, DELETE, APPROVE, EXECUTE, MANAGE
    }
}
