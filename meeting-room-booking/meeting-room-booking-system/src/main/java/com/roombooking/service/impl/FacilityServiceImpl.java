package com.roombooking.service.impl;

import com.roombooking.entity.Facility;
import com.roombooking.repository.FacilityRepository;
import com.roombooking.service.FacilityService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FacilityServiceImpl implements FacilityService {

    private final FacilityRepository facilityRepository;

    public FacilityServiceImpl(FacilityRepository facilityRepository) {
        this.facilityRepository = facilityRepository;
    }

    @Override
    public List<Facility> getAllFacilities() {
        return facilityRepository.findAll();
    }

    @Override
    public Facility getFacilityById(Long id) {
        return facilityRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Facility not found with ID: " + id));
    }

    @Override
    public Facility createFacility(Facility facility) {
        return facilityRepository.save(facility);
    }

    @Override
    public Facility updateFacility(Long id, Facility facilityDetails) {
        Facility facility = getFacilityById(id);

        facility.setFacilityName(facilityDetails.getFacilityName());
        facility.setDescription(facilityDetails.getDescription());

        return facilityRepository.save(facility);
    }

    @Override
    public void deleteFacility(Long id) {
        Facility facility = getFacilityById(id);
        facilityRepository.delete(facility);
    }
}