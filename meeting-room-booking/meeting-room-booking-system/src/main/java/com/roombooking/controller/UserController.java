package com.roombooking.controller;

import java.util.List;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import com.roombooking.dto.UserRequestDTO;
import com.roombooking.dto.UserResponseDTO;
import com.roombooking.entity.Role;
import com.roombooking.entity.User;
import com.roombooking.service.UserService;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    public List<UserResponseDTO> getAllUsers() {
        return userService.getAllUsers()
                .stream()
                .map(UserResponseDTO::fromEntity)
                .toList();
    }

    @GetMapping("/{userId}")
    public UserResponseDTO getUserById(@PathVariable Long userId) {
        User user = userService.getUserById(userId);
        return UserResponseDTO.fromEntity(user);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public UserResponseDTO createUser(
            @Valid @RequestBody UserRequestDTO request) {

        User user = new User();
        user.setEmployeeCode(request.getEmployeeCode());
        user.setFullName(request.getFullName());
        user.setEmail(request.getEmail());

        Role role = new Role();
        role.setRoleId(request.getRoleId());
        user.setRole(role);

        User savedUser = userService.createUser(user);
        return UserResponseDTO.fromEntity(savedUser);
    }
}
