package com.roombooking.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public class RoomRequestDTO {

    @NotBlank(message = "Room name is required.")
    @Size(max = 100, message = "Room name must not exceed 100 characters.")
    private String roomName;

    @NotNull(message = "Capacity is required.")
    @Positive(message = "Capacity must be greater than zero.")
    private Integer capacity;

    @Size(max = 150, message = "Location must not exceed 150 characters.")
    private String location;

    @NotNull(message = "Active status is required.")
    private Boolean isActive;

    public String getRoomName() { return roomName; }
    public void setRoomName(String roomName) { this.roomName = roomName; }
    public Integer getCapacity() { return capacity; }
    public void setCapacity(Integer capacity) { this.capacity = capacity; }
    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }
    public Boolean getIsActive() { return isActive; }
    public void setIsActive(Boolean isActive) { this.isActive = isActive; }
}
