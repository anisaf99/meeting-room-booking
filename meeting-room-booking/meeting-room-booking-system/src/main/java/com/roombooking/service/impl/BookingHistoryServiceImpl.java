package com.roombooking.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.roombooking.entity.BookingHistory;
import com.roombooking.repository.BookingHistoryRepository;
import com.roombooking.service.BookingHistoryService;

@Service
public class BookingHistoryServiceImpl implements BookingHistoryService {

    private final BookingHistoryRepository bookingHistoryRepository;

    public BookingHistoryServiceImpl(
            BookingHistoryRepository bookingHistoryRepository) {
        this.bookingHistoryRepository = bookingHistoryRepository;
    }

    @Override
    public List<BookingHistory> getAllBookingHistories() {
        return bookingHistoryRepository.findAll();
    }

    @Override
    public BookingHistory createBookingHistory(BookingHistory history) {
        return bookingHistoryRepository.save(history);
    }
}