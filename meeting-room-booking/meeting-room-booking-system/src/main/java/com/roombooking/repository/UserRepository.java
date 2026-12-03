package com.roombooking.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.roombooking.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {

}