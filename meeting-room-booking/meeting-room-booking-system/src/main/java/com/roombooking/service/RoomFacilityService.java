package com.roombooking.service;

import java.util.List;

import com.roombooking.entity.RoomFacility;

public interface RoomFacilityService {

    List<RoomFacility> getAllRoomFacilities();

    RoomFacility getRoomFacilityById(Long id);

    RoomFacility createRoomFacility(RoomFacility roomFacility);

    RoomFacility updateRoomFacility(
            Long id, RoomFacility roomFacilityDetails);

    void deleteRoomFacility(Long id);

    // Native SQL query methods
    List<Object[]> findRoomFacilitiesWithNames();

    List<Object[]> countFacilitiesPerRoom();

    List<Object[]> findRoomsWithMinimumTwoFacilities();
}