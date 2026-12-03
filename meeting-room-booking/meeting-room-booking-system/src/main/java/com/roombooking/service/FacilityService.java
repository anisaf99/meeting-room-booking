package com.roombooking.service;

import java.util.List;

import com.roombooking.entity.Facility;

public interface FacilityService {

    List<Facility> getAllFacilities();

    Facility getFacilityById(Long facilityId);

    Facility createFacility(Facility facility);

    Facility updateFacility(Long facilityId, Facility facilityDetails);

    void deleteFacility(Long facilityId);
}