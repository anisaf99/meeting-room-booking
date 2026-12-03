package com.roombooking.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.NotBlank;

public class BookingHistoryRequestDTO {

    @NotNull(message = "Booking ID is required.")
    @Positive(message = "Booking ID must be greater than zero.")
    private Long bookingId;

    private String oldStatus;

    @NotBlank(message = "New status is required.")
    @Size(max = 20, message = "New status must not exceed 20 characters.")
    private String newStatus;

    @NotBlank(message = "Action by is required.")
    @Size(max = 100, message = "Action by must not exceed 100 characters.")
    private String actionBy;

    @Size(max = 255, message = "Remarks must not exceed 255 characters.")
    private String remarks;

    public Long getBookingId() {
        return bookingId;
    }

    public void setBookingId(Long bookingId) {
        this.bookingId = bookingId;
    }

    public String getOldStatus() {
        return oldStatus;
    }

    public void setOldStatus(String oldStatus) {
        this.oldStatus = oldStatus;
    }

    public String getNewStatus() {
        return newStatus;
    }

    public void setNewStatus(String newStatus) {
        this.newStatus = newStatus;
    }

    public String getActionBy() {
        return actionBy;
    }

    public void setActionBy(String actionBy) {
        this.actionBy = actionBy;
    }

    public String getRemarks() {
        return remarks;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }
}