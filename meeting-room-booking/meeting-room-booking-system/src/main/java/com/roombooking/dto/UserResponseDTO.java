package com.roombooking.dto;

import com.roombooking.entity.User;

public class UserResponseDTO {

    private Long userId;
    private String employeeCode;
    private String fullName;
    private String email;
    private Long roleId;
    private String roleName;

    public UserResponseDTO(
            Long userId,
            String employeeCode,
            String fullName,
            String email,
            Long roleId,
            String roleName) {

        this.userId = userId;
        this.employeeCode = employeeCode;
        this.fullName = fullName;
        this.email = email;
        this.roleId = roleId;
        this.roleName = roleName;
    }

    public Long getUserId() {
        return userId;
    }

    public String getEmployeeCode() {
        return employeeCode;
    }

    public String getFullName() {
        return fullName;
    }

    public String getEmail() {
        return email;
    }

    public Long getRoleId() {
        return roleId;
    }

    public String getRoleName() {
        return roleName;
    }

    public static UserResponseDTO fromEntity(User user) {
        return new UserResponseDTO(
                user.getUserId(),
                user.getEmployeeCode(),
                user.getFullName(),
                user.getEmail(),
                user.getRole().getRoleId(),
                user.getRole().getRoleName()
        );
    }
}
