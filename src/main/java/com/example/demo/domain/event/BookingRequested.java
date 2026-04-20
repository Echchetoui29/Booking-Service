package com.example.demo.domain.event;

import java.time.Instant;
import java.util.UUID;

public record BookingRequested(
        UUID bookingId,
        String customerId,
        String serviceType,
        String address,
        Instant occurredOn
) implements BookingEvent {
    public BookingRequested(UUID bookingId, String customerId, String serviceType, String address) {
        this(bookingId, customerId, serviceType, address, Instant.now());
    }
}
