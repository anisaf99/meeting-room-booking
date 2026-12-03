package com.roombooking.service;

import java.util.List;

import com.roombooking.entity.Role;

public interface RoleService {

    List<Role> getAllRoles();

    Role getRoleById(Long roleId);

    Role createRole(Role role);
}