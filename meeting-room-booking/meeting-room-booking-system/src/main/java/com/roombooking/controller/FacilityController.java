package com.roombooking.controller;

import java.util.List;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import com.roombooking.dto.FacilityRequestDTO;
import com.roombooking.dto.FacilityResponseDTO;
import com.roombooking.entity.Facility;
import com.roombooking.service.FacilityService;

@RestController
@RequestMapping("/api/facilities")
public class FacilityController {
    private final FacilityService facilityService;

    public FacilityController(FacilityService facilityService) {
        this.facilityService = facilityService;
    }

    @GetMapping
    public List<FacilityResponseDTO> getAllFacilities() {
        return facilityService.getAllFacilities().stream()
                .map(FacilityResponseDTO::fromEntity).toList();
    }

    @GetMapping("/{facilityId}")
    public FacilityResponseDTO getFacilityById(@PathVariable Long facilityId) {
        return FacilityResponseDTO.fromEntity(
                facilityService.getFacilityById(facilityId));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public FacilityResponseDTO createFacility(
            @Valid @RequestBody FacilityRequestDTO request) {
        Facility facility = new Facility();
        facility.setFacilityName(request.getFacilityName());
        facility.setDescription(request.getDescription());

        return FacilityResponseDTO.fromEntity(
                facilityService.createFacility(facility));
    }
}
