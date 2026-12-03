package com.roombooking.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.roombooking.entity.Facility;

public interface FacilityRepository extends JpaRepository<Facility, Long> {

}