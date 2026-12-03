 package com.roombooking.controller;

import java.util.List;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import com.roombooking.dto.RoleRequestDTO;
import com.roombooking.dto.RoleResponseDTO;
import com.roombooking.entity.Role;
import com.roombooking.service.RoleService;

@RestController
@RequestMapping("/api/roles")
public class RoleController {

    private final RoleService roleService;

    public RoleController(RoleService roleService) {
        this.roleService = roleService;
    }

    @GetMapping
    public List<RoleResponseDTO> getAllRoles() {

        return roleService.getAllRoles()
                .stream()
                .map(RoleResponseDTO::fromEntity)
                .toList();
    }

    @GetMapping("/{roleId}")
    public RoleResponseDTO getRoleById(@PathVariable Long roleId) {

        Role role = roleService.getRoleById(roleId);

        return RoleResponseDTO.fromEntity(role);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public RoleResponseDTO createRole(
            @Valid @RequestBody RoleRequestDTO request) {

        Role role = new Role();
        role.setRoleName(request.getRoleName());

        Role savedRole = roleService.createRole(role);

        return RoleResponseDTO.fromEntity(savedRole);
    }
}