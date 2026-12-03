package com.roombooking.controller;

import java.util.List;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import com.roombooking.dto.BookingRequestDTO;
import com.roombooking.dto.BookingResponseDTO;
import com.roombooking.entity.Booking;
import com.roombooking.entity.Room;
import com.roombooking.entity.User;
import com.roombooking.service.BookingService;

@RestController
@RequestMapping("/api/bookings")
public class BookingController {
    private final BookingService bookingService;

    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    @GetMapping
    public List<BookingResponseDTO> getAllBookings() {
        return bookingService.getAllBookings().stream()
                .map(BookingResponseDTO::fromEntity).toList();
    }

    @GetMapping("/{bookingId}")
    public BookingResponseDTO getBookingById(@PathVariable Long bookingId) {
        return BookingResponseDTO.fromEntity(
                bookingService.getBookingById(bookingId));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public BookingResponseDTO createBooking(
            @Valid @RequestBody BookingRequestDTO request) {
        Booking booking = new Booking();

        Room room = new Room();
        room.setRoomId(request.getRoomId());

        User user = new User();
        user.setUserId(request.getUserId());

        booking.setRoom(room);
        booking.setUser(user);
        booking.setStartTime(request.getStartTime());
        booking.setEndTime(request.getEndTime());
        booking.setPurpose(request.getPurpose());

        return BookingResponseDTO.fromEntity(
                bookingService.createBooking(booking));
    }
}
