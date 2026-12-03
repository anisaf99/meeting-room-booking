package com.roombooking.dto;

public class RoomFacilityCountResponseDTO {

    private Long roomId;
    private String roomName;
    private Long totalFacilities;

    public RoomFacilityCountResponseDTO(
            Long roomId, String roomName, Long totalFacilities) {
        this.roomId = roomId;
        this.roomName = roomName;
        this.totalFacilities = totalFacilities;
    }

    public Long getRoomId() {
        return roomId;
    }

    public String getRoomName() {
        return roomName;
    }

    public Long getTotalFacilities() {
        return totalFacilities;
    }

    public static RoomFacilityCountResponseDTO fromRow(Object[] row) {
        return new RoomFacilityCountResponseDTO(
                ((Number) row[0]).longValue(),
                (String) row[1],
                ((Number) row[2]).longValue()
        );
    }
}