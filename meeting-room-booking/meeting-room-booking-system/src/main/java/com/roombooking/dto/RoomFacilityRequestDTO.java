package com.roombooking.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class RoomFacilityRequestDTO {
    @NotNull(message = "Room ID is required.")
    @Positive(message = "Room ID must be greater than zero.")
    private Long roomId;

    @NotNull(message = "Facility ID is required.")
    @Positive(message = "Facility ID must be greater than zero.")
    private Long facilityId;

    public Long getRoomId() { return roomId; }
    public void setRoomId(Long roomId) { this.roomId = roomId; }
    public Long getFacilityId() { return facilityId; }
    public void setFacilityId(Long facilityId) { this.facilityId = facilityId; }
}
