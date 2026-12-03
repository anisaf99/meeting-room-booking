package com.roombooking.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.roombooking.entity.Role;
import com.roombooking.repository.RoleRepository;
import com.roombooking.service.RoleService;

@Service
public class RoleServiceImpl implements RoleService {

    private final RoleRepository roleRepository;

    public RoleServiceImpl(RoleRepository roleRepository) {
        this.roleRepository = roleRepository;
    }

    @Override
    public List<Role> getAllRoles() {
        return roleRepository.findAll();
    }

    @Override
    public Role getRoleById(Long roleId) {
        return roleRepository.findById(roleId)
                .orElseThrow(() -> new RuntimeException("Role not found with ID: " + roleId));
    }

    @Override
    public Role createRole(Role role) {
        return roleRepository.save(role);
    }
}