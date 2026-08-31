package com.domainverse.service;

import com.domainverse.dto.RoleDto;

import java.util.List;

public interface RoleService {

    List<RoleDto> getAllRoles();

    RoleDto getRoleById(Long id);

    RoleDto getRoleByName(String name);
}
