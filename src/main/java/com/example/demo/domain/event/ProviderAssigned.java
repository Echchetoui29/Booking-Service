package com.example.demo.domain.event;

import java.time.Instant;
import java.util.UUID;

public record ProviderAssigned(
        UUID bookingId,
        String providerId,
        Instant occurredOn
) implements BookingEvent {
    public ProviderAssigned(UUID bookingId, String providerId) {
        this(bookingId, providerId, Instant.now());
    }
}
