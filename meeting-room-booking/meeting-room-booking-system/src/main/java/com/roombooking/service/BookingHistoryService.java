package com.roombooking.service;

import java.util.List;
import com.roombooking.entity.BookingHistory;

public interface BookingHistoryService {

    List<BookingHistory> getAllBookingHistories();

    BookingHistory createBookingHistory(BookingHistory bookingHistory);
}