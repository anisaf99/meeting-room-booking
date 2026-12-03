package com.roombooking.dto;

import com.roombooking.entity.Role;

public class RoleResponseDTO {

    private Long roleId;
    private String roleName;

    public RoleResponseDTO(Long roleId, String roleName) {
        this.roleId = roleId;
        this.roleName = roleName;
    }

    public Long getRoleId() {
        return roleId;
    }

    public String getRoleName() {
        return roleName;
    }

    public static RoleResponseDTO fromEntity(Role role) {
        return new RoleResponseDTO(
            role.getRoleId(),
            role.getRoleName()
        );
    }
}