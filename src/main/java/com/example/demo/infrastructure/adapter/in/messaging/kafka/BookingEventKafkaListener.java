package com.example.demo.infrastructure.adapter.in.messaging.kafka;

import com.example.demo.domain.event.BookingCompleted;
import com.example.demo.domain.event.BookingRequested;
import com.example.demo.domain.event.ProviderAssigned;
import com.example.demo.infrastructure.adapter.out.persistence.mongo.BookingDocument;
import com.example.demo.infrastructure.adapter.out.persistence.mongo.MongoBookingRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class BookingEventKafkaListener {

    private static final Logger log = LoggerFactory.getLogger(BookingEventKafkaListener.class);
    private final MongoBookingRepository repository;
    private final ObjectMapper objectMapper;

    public BookingEventKafkaListener(MongoBookingRepository repository, ObjectMapper objectMapper) {
        this.repository = repository;
        this.objectMapper = objectMapper;
    }

    @KafkaListener(topics = "booking-events", groupId = "booking-query-group")
    public void listen(String message) {
        try {
            // Because our events are polymorphic or varying, we might need to parse into a JsonNode first
            // to find the event type, or use a custom deserializer. For simplicity, we can do a naive check.
            
            if (message.contains("BookingRequested")) {
                BookingRequested event = objectMapper.readValue(message, BookingRequested.class);
                BookingDocument doc = new BookingDocument(
                        event.bookingId().toString(),
                        event.customerId(),
                        event.serviceType(),
                        event.address(),
                        "REQUESTED"
                );
                repository.save(doc);
                log.info("Saved new BookingDocument {}", doc.getId());
            } else if (message.contains("ProviderAssigned")) {
                ProviderAssigned event = objectMapper.readValue(message, ProviderAssigned.class);
                repository.findById(event.bookingId().toString()).ifPresent(doc -> {
                    doc.setProviderId(event.providerId());
                    doc.setStatus("ASSIGNED");
                    repository.save(doc);
                    log.info("Updated BookingDocument {} with provider", doc.getId());
                });
            } else if (message.contains("BookingCompleted")) {
                BookingCompleted event = objectMapper.readValue(message, BookingCompleted.class);
                repository.findById(event.bookingId().toString()).ifPresent(doc -> {
                    doc.setStatus("COMPLETED");
                    repository.save(doc);
                    log.info("Completed BookingDocument {}", doc.getId());
                });
            }
        } catch (Exception e) {
            log.error("Error processing message: {}", message, e);
        }
    }
}
