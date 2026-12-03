package com.roombooking.dto;

public class RoomFacilityDetailsResponseDTO {

    private String roomName;
    private String facilityName;

    public RoomFacilityDetailsResponseDTO(
            String roomName, String facilityName) {
        this.roomName = roomName;
        this.facilityName = facilityName;
    }

    public String getRoomName() {
        return roomName;
    }

    public String getFacilityName() {
        return facilityName;
    }

    public static RoomFacilityDetailsResponseDTO fromRow(Object[] row) {
        return new RoomFacilityDetailsResponseDTO(
                (String) row[0],
                (String) row[1]
        );
    }
}