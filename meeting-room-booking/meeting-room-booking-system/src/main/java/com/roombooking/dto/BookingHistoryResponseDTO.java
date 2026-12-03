package com.roombooking.dto;

import java.time.LocalDateTime;

import com.roombooking.entity.BookingHistory;

public class BookingHistoryResponseDTO {

    private Long historyId;
    private Long bookingId;
    private String oldStatus;
    private String newStatus;
    private String actionBy;
    private LocalDateTime actionDate;
    private String remarks;

    public BookingHistoryResponseDTO(
            Long historyId,
            Long bookingId,
            String oldStatus,
            String newStatus,
            String actionBy,
            LocalDateTime actionDate,
            String remarks) {

        this.historyId = historyId;
        this.bookingId = bookingId;
        this.oldStatus = oldStatus;
        this.newStatus = newStatus;
        this.actionBy = actionBy;
        this.actionDate = actionDate;
        this.remarks = remarks;
    }

    public Long getHistoryId() {
        return historyId;
    }

    public Long getBookingId() {
        return bookingId;
    }

    public String getOldStatus() {
        return oldStatus;
    }

    public String getNewStatus() {
        return newStatus;
    }

    public String getActionBy() {
        return actionBy;
    }

    public LocalDateTime getActionDate() {
        return actionDate;
    }

    public String getRemarks() {
        return remarks;
    }

    public static BookingHistoryResponseDTO fromEntity(
            BookingHistory history) {

        return new BookingHistoryResponseDTO(
                history.getHistoryId(),
                history.getBooking().getBookingId(),
                history.getOldStatus(),
                history.getNewStatus(),
                history.getActionBy(),
                history.getActionDate(),
                history.getRemarks()
        );
    }
}
