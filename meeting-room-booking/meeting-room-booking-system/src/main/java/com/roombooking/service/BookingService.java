package com.roombooking.service;

import java.util.List;

import com.roombooking.entity.Booking;

public interface BookingService {

    List<Booking> getAllBookings();

    Booking getBookingById(Long bookingId);

    Booking createBooking(Booking booking);

}