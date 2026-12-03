package com.roombooking.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.roombooking.entity.BookingHistory;

public interface BookingHistoryRepository extends JpaRepository<BookingHistory, Long> {

}