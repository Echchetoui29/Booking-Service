package com.example.demo.infrastructure.adapter.out.persistence.postgres;

import com.example.demo.domain.event.BookingEvent;
import com.example.demo.domain.model.BookingId;
import com.example.demo.domain.port.out.EventStorePort;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class PostgresEventStoreAdapter implements EventStorePort {

    private final EventEntityRepository repository;
    private final ObjectMapper objectMapper;

    public PostgresEventStoreAdapter(EventEntityRepository repository, ObjectMapper objectMapper) {
        this.repository = repository;
        this.objectMapper = objectMapper;
        // make sure objectMapper handles Instant properly in your global config
    }

    @Override
    public void saveEvents(BookingId bookingId, List<BookingEvent> events, int expectedVersion) {
        List<EventEntity> entities = events.stream().map(event -> {
            try {
                String eventData = objectMapper.writeValueAsString(event);
                return new EventEntity(
                        bookingId.value(),
                        event.getClass().getSimpleName(),
                        eventData,
                        event.occurredOn()
                );
            } catch (JsonProcessingException e) {
                throw new RuntimeException("Failed to serialize event", e);
            }
        }).collect(Collectors.toList());

        repository.saveAll(entities);
    }

    @Override
    public List<BookingEvent> getEventsForAggregate(BookingId bookingId) {
        List<EventEntity> entities = repository.findByAggregateIdOrderByIdAsc(bookingId.value());
        return entities.stream().map(entity -> {
            try {
                Class<?> eventClass = Class.forName("com.example.demo.domain.event." + entity.getEventType());
                return (BookingEvent) objectMapper.readValue(entity.getEventData(), eventClass);
            } catch (Exception e) {
                throw new RuntimeException("Failed to deserialize event", e);
            }
        }).collect(Collectors.toList());
    }
}
