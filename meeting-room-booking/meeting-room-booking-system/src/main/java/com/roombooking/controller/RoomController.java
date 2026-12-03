package com.roombooking.controller;

import java.util.List;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import com.roombooking.dto.RoomRequestDTO;
import com.roombooking.dto.RoomResponseDTO;
import com.roombooking.entity.Room;
import com.roombooking.service.RoomService;

@RestController
@RequestMapping("/api/rooms")
public class RoomController {
    private final RoomService roomService;

    public RoomController(RoomService roomService) {
        this.roomService = roomService;
    }

    @GetMapping
    public List<RoomResponseDTO> getAllRooms() {
        return roomService.getAllRooms().stream()
                .map(RoomResponseDTO::fromEntity).toList();
    }

    @GetMapping("/{roomId}")
    public RoomResponseDTO getRoomById(@PathVariable Long roomId) {
        return RoomResponseDTO.fromEntity(roomService.getRoomById(roomId));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public RoomResponseDTO createRoom(@Valid @RequestBody RoomRequestDTO request) {
        Room room = new Room();
        room.setRoomName(request.getRoomName());
        room.setCapacity(request.getCapacity());
        room.setLocation(request.getLocation());
        room.setIsActive(request.getIsActive());

        return RoomResponseDTO.fromEntity(roomService.createRoom(room));
    }
}
