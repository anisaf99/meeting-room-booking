package com.roombooking.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class FacilityRequestDTO {
    @NotBlank(message = "Facility name is required.")
    @Size(max = 100, message = "Facility name must not exceed 100 characters.")
    private String facilityName;

    @Size(max = 255, message = "Description must not exceed 255 characters.")
    private String description;

    public String getFacilityName() { return facilityName; }
    public void setFacilityName(String facilityName) { this.facilityName = facilityName; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}
