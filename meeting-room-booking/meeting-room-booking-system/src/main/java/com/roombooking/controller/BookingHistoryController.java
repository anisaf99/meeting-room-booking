package com.roombooking.controller;

import java.time.LocalDateTime;
import java.util.List;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import com.roombooking.dto.BookingHistoryRequestDTO;
import com.roombooking.dto.BookingHistoryResponseDTO;
import com.roombooking.entity.Booking;
import com.roombooking.entity.BookingHistory;
import com.roombooking.repository.BookingRepository;
import com.roombooking.service.BookingHistoryService;

@RestController
@RequestMapping("/api/booking-history")
public class BookingHistoryController {

    private final BookingHistoryService bookingHistoryService;
    private final BookingRepository bookingRepository;

    public BookingHistoryController(
            BookingHistoryService bookingHistoryService,
            BookingRepository bookingRepository) {

        this.bookingHistoryService = bookingHistoryService;
        this.bookingRepository = bookingRepository;
    }

    @GetMapping
    public List<BookingHistoryResponseDTO> getAllBookingHistories() {

        return bookingHistoryService.getAllBookingHistories()
                .stream()
                .map(BookingHistoryResponseDTO::fromEntity)
                .toList();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public BookingHistoryResponseDTO createBookingHistory(
            @Valid @RequestBody BookingHistoryRequestDTO request) {

        Booking booking = bookingRepository.findById(request.getBookingId())
                .orElseThrow(() ->
                        new RuntimeException(
                                "Booking not found with ID: "
                                        + request.getBookingId()));

        BookingHistory history = new BookingHistory();

        history.setBooking(booking);
        history.setOldStatus(request.getOldStatus());
        history.setNewStatus(request.getNewStatus());
        history.setActionBy(request.getActionBy());
        history.setActionDate(LocalDateTime.now());
        history.setRemarks(request.getRemarks());

        return BookingHistoryResponseDTO.fromEntity(
                bookingHistoryService.createBookingHistory(history));
    }
}