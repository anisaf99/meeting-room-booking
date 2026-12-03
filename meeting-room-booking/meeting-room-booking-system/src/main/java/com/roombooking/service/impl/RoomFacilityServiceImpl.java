package com.roombooking.service.impl;

import com.roombooking.entity.RoomFacility;
import com.roombooking.repository.RoomFacilityRepository;
import com.roombooking.service.RoomFacilityService;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RoomFacilityServiceImpl implements RoomFacilityService {

    private final RoomFacilityRepository roomFacilityRepository;

    public RoomFacilityServiceImpl(
            RoomFacilityRepository roomFacilityRepository) {

        this.roomFacilityRepository = roomFacilityRepository;
    }

    @Override
    public List<RoomFacility> getAllRoomFacilities() {
        return roomFacilityRepository.findAll();
    }

    @Override
    public RoomFacility getRoomFacilityById(Long id) {
        return roomFacilityRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Room facility not found with ID: " + id));
    }

    @Override
    public RoomFacility createRoomFacility(RoomFacility roomFacility) {
        return roomFacilityRepository.save(roomFacility);
    }

    @Override
    public RoomFacility updateRoomFacility(
            Long id, RoomFacility roomFacilityDetails) {

        RoomFacility roomFacility = getRoomFacilityById(id);

        roomFacility.setRoom(roomFacilityDetails.getRoom());
        roomFacility.setFacility(roomFacilityDetails.getFacility());

        return roomFacilityRepository.save(roomFacility);
    }

    @Override
    public void deleteRoomFacility(Long id) {
        RoomFacility roomFacility = getRoomFacilityById(id);
        roomFacilityRepository.delete(roomFacility);
    }

    // Native SQL query methods

    @Override
    public List<Object[]> findRoomFacilitiesWithNames() {
        return roomFacilityRepository.findRoomFacilitiesWithNames();
    }

    @Override
    public List<Object[]> countFacilitiesPerRoom() {
        return roomFacilityRepository.countFacilitiesPerRoom();
    }

    @Override
    public List<Object[]> findRoomsWithMinimumTwoFacilities() {
        return roomFacilityRepository.findRoomsWithMinimumTwoFacilities();
    }
}