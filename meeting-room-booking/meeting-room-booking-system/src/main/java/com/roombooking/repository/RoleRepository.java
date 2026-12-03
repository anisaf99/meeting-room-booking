package com.roombooking.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.roombooking.entity.Role;

public interface RoleRepository extends JpaRepository<Role, Long> {

}