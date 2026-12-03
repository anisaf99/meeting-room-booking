package com.roombooking.dto;

import com.roombooking.entity.Facility;

public class FacilityResponseDTO {
    private Long facilityId;
    private String facilityName;
    private String description;

    public FacilityResponseDTO(Long facilityId, String facilityName, String description) {
        this.facilityId = facilityId;
        this.facilityName = facilityName;
        this.description = description;
    }

    public Long getFacilityId() { return facilityId; }
    public String getFacilityName() { return facilityName; }
    public String getDescription() { return description; }

    public static FacilityResponseDTO fromEntity(Facility facility) {
        return new FacilityResponseDTO(facility.getFacilityId(),
                facility.getFacilityName(), facility.getDescription());
    }
}
