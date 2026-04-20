package com.example.demo.domain.port.out;

import com.example.demo.domain.event.BookingEvent;
import com.example.demo.domain.model.BookingId;

import java.util.List;

public interface EventStorePort {
    void saveEvents(BookingId bookingId, List<BookingEvent> events, int expectedVersion);
    List<BookingEvent> getEventsForAggregate(BookingId bookingId);
}
