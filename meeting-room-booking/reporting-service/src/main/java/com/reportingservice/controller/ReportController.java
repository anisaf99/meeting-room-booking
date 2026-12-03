package com.reportingservice.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.reportingservice.dto.BookingSummaryDTO;
import com.reportingservice.service.ReportService;

@RestController
@RequestMapping("/api/reports")
public class ReportController {

    private final ReportService reportService;

    public ReportController(ReportService reportService) {
        this.reportService = reportService;
    }

    @GetMapping("/booking-summary")
    public BookingSummaryDTO getBookingSummary() {
        return reportService.getBookingSummary();
    }
}