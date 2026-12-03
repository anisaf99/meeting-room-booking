package com.reportingservice.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.reportingservice.client.BookingClient;
import com.reportingservice.dto.BookingResponseDTO;
import com.reportingservice.dto.BookingSummaryDTO;
import com.reportingservice.service.ReportService;

@Service
public class ReportServiceImpl implements ReportService {

    private final BookingClient bookingClient;

    public ReportServiceImpl(BookingClient bookingClient) {
        this.bookingClient = bookingClient;
    }

    @Override
    public BookingSummaryDTO getBookingSummary() {

        List<BookingResponseDTO> bookings =
                bookingClient.getAllBookings();

        long total = bookings.size();

        long pending = bookings.stream()
                .filter(b -> "PENDING".equalsIgnoreCase(b.getStatus()))
                .count();

        long approved = bookings.stream()
                .filter(b -> "APPROVED".equalsIgnoreCase(b.getStatus()))
                .count();

        long rejected = bookings.stream()
                .filter(b -> "REJECTED".equalsIgnoreCase(b.getStatus()))
                .count();

        long cancelled = bookings.stream()
                .filter(b -> "CANCELLED".equalsIgnoreCase(b.getStatus()))
                .count();

        return new BookingSummaryDTO(
                total,
                pending,
                approved,
                rejected,
                cancelled
        );
    }
}