package com.example.demo.domain.event;

import java.time.Instant;
import java.util.UUID;

public sealed interface BookingEvent permits BookingRequested, ProviderAssigned, BookingCompleted {
    UUID bookingId();
    Instant occurredOn();
}
