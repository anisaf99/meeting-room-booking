package com.roombooking.dto;

import java.time.LocalDateTime;

import com.roombooking.entity.Booking;
import com.roombooking.entity.BookingStatus;

public class BookingResponseDTO {
    private Long bookingId;
    private Long roomId;
    private Long userId;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private String purpose;
    private BookingStatus status;
    private LocalDateTime createdAt;

    public BookingResponseDTO(Long bookingId, Long roomId, Long userId,
            LocalDateTime startTime, LocalDateTime endTime, String purpose,
            BookingStatus status, LocalDateTime createdAt) {
        this.bookingId = bookingId;
        this.roomId = roomId;
        this.userId = userId;
        this.startTime = startTime;
        this.endTime = endTime;
        this.purpose = purpose;
        this.status = status;
        this.createdAt = createdAt;
    }

    public Long getBookingId() { return bookingId; }
    public Long getRoomId() { return roomId; }
    public Long getUserId() { return userId; }
    public LocalDateTime getStartTime() { return startTime; }
    public LocalDateTime getEndTime() { return endTime; }
    public String getPurpose() { return purpose; }
    public BookingStatus getStatus() { return status; }
    public LocalDateTime getCreatedAt() { return createdAt; }

    public static BookingResponseDTO fromEntity(Booking booking) {
        return new BookingResponseDTO(
                booking.getBookingId(),
                booking.getRoom().getRoomId(),
                booking.getUser().getUserId(),
                booking.getStartTime(),
                booking.getEndTime(),
                booking.getPurpose(),
                booking.getStatus(),
                booking.getCreatedAt());
    }
}
