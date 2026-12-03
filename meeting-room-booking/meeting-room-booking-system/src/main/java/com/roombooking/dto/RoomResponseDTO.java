package com.roombooking.dto;

import com.roombooking.entity.Room;

public class RoomResponseDTO {
    private Long roomId;
    private String roomName;
    private Integer capacity;
    private String location;
    private Boolean isActive;

    public RoomResponseDTO(Long roomId, String roomName, Integer capacity,
                           String location, Boolean isActive) {
        this.roomId = roomId;
        this.roomName = roomName;
        this.capacity = capacity;
        this.location = location;
        this.isActive = isActive;
    }

    public Long getRoomId() { return roomId; }
    public String getRoomName() { return roomName; }
    public Integer getCapacity() { return capacity; }
    public String getLocation() { return location; }
    public Boolean getIsActive() { return isActive; }

    public static RoomResponseDTO fromEntity(Room room) {
        return new RoomResponseDTO(room.getRoomId(), room.getRoomName(),
                room.getCapacity(), room.getLocation(), room.getIsActive());
    }
}
