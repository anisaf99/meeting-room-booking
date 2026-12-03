package com.roombooking.dto;

import com.roombooking.entity.RoomFacility;

public class RoomFacilityResponseDTO {
    private Long roomFacilityId;
    private Long roomId;
    private Long facilityId;

    public RoomFacilityResponseDTO(Long roomFacilityId, Long roomId, Long facilityId) {
        this.roomFacilityId = roomFacilityId;
        this.roomId = roomId;
        this.facilityId = facilityId;
    }

    public Long getRoomFacilityId() { return roomFacilityId; }
    public Long getRoomId() { return roomId; }
    public Long getFacilityId() { return facilityId; }

    public static RoomFacilityResponseDTO fromEntity(RoomFacility roomFacility) {
        return new RoomFacilityResponseDTO(
                roomFacility.getRoomFacilityId(),
                roomFacility.getRoom().getRoomId(),
                roomFacility.getFacility().getFacilityId());
    }
}
