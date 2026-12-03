package com.roombooking.service;

import java.util.List;
import com.roombooking.entity.Room;

public interface RoomService {

    List<Room> getAllRooms();

    Room getRoomById(Long roomId);

    Room createRoom(Room room);

    Room updateRoom(Long id, Room roomDetails);

    void deleteRoom(Long id);
}