package com.roombooking.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.roombooking.entity.Role;
import com.roombooking.entity.User;
import com.roombooking.repository.RoleRepository;
import com.roombooking.repository.UserRepository;
import com.roombooking.service.UserService;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;

    public UserServiceImpl(
            UserRepository userRepository,
            RoleRepository roleRepository) {

        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
    }

    @Override
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    @Override
    public User getUserById(Long userId) {
        return userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException(
                        "User not found with ID: " + userId));
    }

    @Override
    public User createUser(User user) {
        Long roleId = user.getRole().getRoleId();

        Role role = roleRepository.findById(roleId)
                .orElseThrow(() -> new RuntimeException(
                        "Role not found with ID: " + roleId));

        user.setRole(role);
        return userRepository.save(user);
    }
}
