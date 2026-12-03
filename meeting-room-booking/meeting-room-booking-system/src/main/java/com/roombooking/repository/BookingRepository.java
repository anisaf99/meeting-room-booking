
package com.roombooking.repository;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.roombooking.entity.Booking;

public interface BookingRepository extends JpaRepository<Booking, Long> {

    @Query("""
        SELECT CASE WHEN COUNT(b) > 0 THEN true ELSE false END
        FROM Booking b
        WHERE b.room.roomId = :roomId
          AND b.status IN (
              com.roombooking.entity.BookingStatus.PENDING,
              com.roombooking.entity.BookingStatus.APPROVED
          )
          AND b.startTime < :endTime
          AND b.endTime > :startTime
    """)
    boolean existsOverlappingBooking(
            @Param("roomId") Long roomId,
            @Param("startTime") LocalDateTime startTime,
            @Param("endTime") LocalDateTime endTime
    );

    @Query("""
        SELECT b
        FROM Booking b
        WHERE b.room.roomId = :roomId
          AND b.status IN (
              com.roombooking.entity.BookingStatus.PENDING,
              com.roombooking.entity.BookingStatus.APPROVED
          )
          AND b.startTime < :endTime
          AND b.endTime > :startTime
    """)
    List<Booking> findOverlappingBookings(
            @Param("roomId") Long roomId,
            @Param("startTime") LocalDateTime startTime,
            @Param("endTime") LocalDateTime endTime
    );
}
