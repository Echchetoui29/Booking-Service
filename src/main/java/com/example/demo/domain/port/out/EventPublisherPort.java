package com.example.demo.domain.port.out;

import com.example.demo.domain.event.BookingEvent;

public interface EventPublisherPort {
    void publish(BookingEvent event);
}
