package com.roombooking.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.roombooking.entity.RoomFacility;

public interface RoomFacilityRepository extends JpaRepository<RoomFacility, Long> {

    // Native SQL JOIN: Retrieve room names and their facility names
    @Query(value = """
            SELECT
                R.ROOM_NAME,
                F.FACILITY_NAME
            FROM MST_ROOM R
            JOIN ROOM_FACILITY RF
                ON R.ROOM_ID = RF.ROOM_ID
            JOIN MST_FACILITY F
                ON RF.FACILITY_ID = F.FACILITY_ID
            """, nativeQuery = true)
    List<Object[]> findRoomFacilitiesWithNames();
    
    @Query(value = """
            SELECT
                R.ROOM_ID,
                R.ROOM_NAME,
                COUNT(RF.FACILITY_ID) AS TOTAL_FACILITIES
            FROM MST_ROOM R
            LEFT JOIN ROOM_FACILITY RF
                ON R.ROOM_ID = RF.ROOM_ID
            GROUP BY
                R.ROOM_ID,
                R.ROOM_NAME
            ORDER BY
                TOTAL_FACILITIES DESC
            """, nativeQuery = true)
    List<Object[]> countFacilitiesPerRoom();
    
    @Query(value = """
            SELECT
                R.ROOM_ID,
                R.ROOM_NAME,
                COUNT(RF.FACILITY_ID) AS TOTAL_FACILITIES
            FROM MST_ROOM R
            LEFT JOIN ROOM_FACILITY RF
                ON R.ROOM_ID = RF.ROOM_ID
            GROUP BY
                R.ROOM_ID,
                R.ROOM_NAME
            HAVING COUNT(RF.FACILITY_ID) >= 2
            ORDER BY
                TOTAL_FACILITIES DESC
            """, nativeQuery = true)
    List<Object[]> findRoomsWithMinimumTwoFacilities();

}