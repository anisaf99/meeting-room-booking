
package com.roombooking.service.impl;

import com.roombooking.entity.Booking;
import com.roombooking.entity.BookingStatus;
import com.roombooking.repository.BookingRepository;
import com.roombooking.service.BookingService;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookingServiceImpl implements BookingService {

    private final BookingRepository bookingRepository;

    public BookingServiceImpl(BookingRepository bookingRepository) {
        this.bookingRepository = bookingRepository;
    }

    @Override
    public List<Booking> getAllBookings() {
        return bookingRepository.findAll();
    }

    @Override
    public Booking getBookingById(Long id) {
        return bookingRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Booking not found with ID: " + id));
    }

    @Override
    public Booking createBooking(Booking booking) {

        // Validate booking time
        if (!booking.getStartTime().isBefore(booking.getEndTime())) {
            throw new IllegalArgumentException(
                    "Start time must be before end time.");
        }

        // Check existing bookings
        List<Booking> existingBookings = bookingRepository.findAll();

        for (Booking existing : existingBookings) {

            boolean sameRoom = existing.getRoom().getRoomId()
                    .equals(booking.getRoom().getRoomId());

            boolean validStatus =
                    existing.getStatus() == BookingStatus.PENDING ||
                    existing.getStatus() == BookingStatus.APPROVED;

            boolean overlapping =
                    existing.getStartTime().isBefore(booking.getEndTime()) &&
                    existing.getEndTime().isAfter(booking.getStartTime());

            if (sameRoom && validStatus && overlapping) {
                throw new IllegalArgumentException(
                        "This room is already booked during the selected time.");
            }
        }

        return bookingRepository.save(booking);
    }
}