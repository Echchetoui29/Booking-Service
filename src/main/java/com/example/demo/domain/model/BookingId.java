package com.example.demo.domain.model;

import java.util.UUID;

public record BookingId(UUID value) {
    public static BookingId generate() {
        return new BookingId(UUID.randomUUID());
    }

    public static BookingId fromString(String id) {
        return new BookingId(UUID.fromString(id));
    }
}
