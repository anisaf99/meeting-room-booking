package com.roombooking.controller;

import java.util.List;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import com.roombooking.dto.RoomFacilityRequestDTO;
import com.roombooking.dto.RoomFacilityResponseDTO;
import com.roombooking.dto.RoomFacilityDetailsResponseDTO;
import com.roombooking.dto.RoomFacilityCountResponseDTO;

import com.roombooking.entity.Facility;
import com.roombooking.entity.Room;
import com.roombooking.entity.RoomFacility;

import com.roombooking.service.RoomFacilityService;

@RestController
@RequestMapping("/api/room-facilities")
public class RoomFacilityController {

    private final RoomFacilityService roomFacilityService;

    public RoomFacilityController(RoomFacilityService roomFacilityService) {
        this.roomFacilityService = roomFacilityService;
    }

    // Get all room facilities
    @GetMapping
    public List<RoomFacilityResponseDTO> getAllRoomFacilities() {
        return roomFacilityService.getAllRoomFacilities().stream()
                .map(RoomFacilityResponseDTO::fromEntity)
                .toList();
    }

    // Create room facility
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public RoomFacilityResponseDTO createRoomFacility(
            @Valid @RequestBody RoomFacilityRequestDTO request) {

        Room room = new Room();
        room.setRoomId(request.getRoomId());

        Facility facility = new Facility();
        facility.setFacilityId(request.getFacilityId());

        RoomFacility roomFacility = new RoomFacility();
        roomFacility.setRoom(room);
        roomFacility.setFacility(facility);

        return RoomFacilityResponseDTO.fromEntity(
                roomFacilityService.createRoomFacility(roomFacility));
    }

    // Native SQL JOIN: Get room and facility names
    @GetMapping("/details")
    public List<RoomFacilityDetailsResponseDTO> getRoomFacilityDetails() {
        return roomFacilityService.findRoomFacilitiesWithNames()
                .stream()
                .map(RoomFacilityDetailsResponseDTO::fromRow)
                .toList();
    }

    // Native SQL GROUP BY: Count facilities per room
    @GetMapping("/count")
    public List<RoomFacilityCountResponseDTO> countFacilitiesPerRoom() {
        return roomFacilityService.countFacilitiesPerRoom()
                .stream()
                .map(RoomFacilityCountResponseDTO::fromRow)
                .toList();
    }

    // Native SQL HAVING: Get rooms with at least two facilities
    @GetMapping("/minimum-two")
    public List<RoomFacilityCountResponseDTO> getRoomsWithMinimumTwoFacilities() {
        return roomFacilityService.findRoomsWithMinimumTwoFacilities()
                .stream()
                .map(RoomFacilityCountResponseDTO::fromRow)
                .toList();
    }
}