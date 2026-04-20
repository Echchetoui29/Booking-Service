package com.example.demo.domain.event;

import java.time.Instant;
import java.util.UUID;

public record BookingCompleted(
        UUID bookingId,
        Instant occurredOn
) implements BookingEvent {
    public BookingCompleted(UUID bookingId) {
        this(bookingId, Instant.now());
    }
}
