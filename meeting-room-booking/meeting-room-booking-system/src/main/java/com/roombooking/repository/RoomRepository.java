package com.roombooking.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.roombooking.entity.Room;

public interface RoomRepository extends JpaRepository<Room, Long> {

    // Native SQL: Retrieve all active rooms
    @Query(value = "SELECT * FROM MST_ROOM WHERE IS_ACTIVE = TRUE",
           nativeQuery = true)
    List<Room> findActiveRooms();

}