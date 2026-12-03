package com.roombooking.service;

import java.util.List;
import com.roombooking.entity.User;

public interface UserService {

    List<User> getAllUsers();

    User getUserById(Long userId);

    User createUser(User user);
}