package com.example.demo.application.handler;

import com.example.demo.application.command.CreateBookingCommand;
import com.example.demo.domain.event.BookingEvent;
import com.example.demo.domain.model.Booking;
import com.example.demo.domain.model.BookingId;
import com.example.demo.domain.port.out.EventPublisherPort;
import com.example.demo.domain.port.out.EventStorePort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class CreateBookingCommandHandler {

    private final EventStorePort eventStorePort;
    private final EventPublisherPort eventPublisherPort;

    public CreateBookingCommandHandler(EventStorePort eventStorePort, EventPublisherPort eventPublisherPort) {
        this.eventStorePort = eventStorePort;
        this.eventPublisherPort = eventPublisherPort;
    }

    @Transactional
    public BookingId handle(CreateBookingCommand command) {
        BookingId newId = BookingId.generate();

        Booking booking = Booking.request(
                newId,
                command.customerId(),
                command.serviceType(),
                command.address()
        );

        List<BookingEvent> changes = booking.getUncommittedChanges();
        
        // Save events to Event Store (expectedVersion = 0 since it's a new aggregate)
        eventStorePort.saveEvents(newId, changes, 0);

        // Publish events to Kafka
        for (BookingEvent event : changes) {
            eventPublisherPort.publish(event);
        }

        booking.markChangesAsCommitted();

        return newId;
    }
}
