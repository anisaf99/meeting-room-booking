package com.reportingservice.client;

import java.util.List;

import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import com.reportingservice.dto.BookingResponseDTO;

@Component
public class BookingClient {

    private final RestClient restClient;

    public BookingClient(RestClient.Builder builder) {
        this.restClient = builder
                .baseUrl("http://localhost:8090")
                .build();
    }

    public List<BookingResponseDTO> getAllBookings() {

        return restClient.get()
                .uri("/api/bookings")
                .retrieve()
                .body(new ParameterizedTypeReference<List<BookingResponseDTO>>() {});
    }
}