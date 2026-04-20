package com.example.demo.domain.model;

import com.example.demo.domain.event.BookingCompleted;
import com.example.demo.domain.event.BookingEvent;
import com.example.demo.domain.event.BookingRequested;
import com.example.demo.domain.event.ProviderAssigned;

import java.util.ArrayList;
import java.util.List;

public class Booking {

    private BookingId id;
    private String customerId;
    private String serviceType;
    private String address;
    private String providerId;
    private Status status;

    private final List<BookingEvent> uncommittedChanges = new ArrayList<>();

    public enum Status {
        REQUESTED, ASSIGNED, COMPLETED
    }

    public Booking(List<BookingEvent> history) {
        for (BookingEvent event : history) {
            applyChange(event, false);
        }
    }

    private Booking() {
    }

    public static Booking request(BookingId id, String customerId, String serviceType, String address) {
        Booking booking = new Booking();
        booking.applyChange(new BookingRequested(id.value(), customerId, serviceType, address), true);
        return booking;
    }

    public void assignProvider(String providerId) {
        if (this.status != Status.REQUESTED) {
            throw new IllegalStateException("Booking must be REQUESTED to assign a provider");
        }
        applyChange(new ProviderAssigned(this.id.value(), providerId), true);
    }

    public void complete() {
        if (this.status != Status.ASSIGNED) {
            throw new IllegalStateException("Booking must be ASSIGNED to be completed");
        }
        applyChange(new BookingCompleted(this.id.value()), true);
    }

    private void applyChange(BookingEvent event, boolean isNew) {
        apply(event);
        if (isNew) {
            uncommittedChanges.add(event);
        }
    }

    private void apply(BookingEvent event) {
        if (event instanceof BookingRequested e) {
            this.id = new BookingId(e.bookingId());
            this.customerId = e.customerId();
            this.serviceType = e.serviceType();
            this.address = e.address();
            this.status = Status.REQUESTED;
        } else if (event instanceof ProviderAssigned e) {
            this.providerId = e.providerId();
            this.status = Status.ASSIGNED;
        } else if (event instanceof BookingCompleted) {
            this.status = Status.COMPLETED;
        }
    }

    public List<BookingEvent> getUncommittedChanges() {
        return List.copyOf(uncommittedChanges);
    }

    public void markChangesAsCommitted() {
        uncommittedChanges.clear();
    }

    // Getters for current state if needed (usually only ID is needed by the command handler to save)
    public BookingId getId() {
        return id;
    }

    public String getCustomerId() {
        return customerId;
    }

    public String getServiceType() {
        return serviceType;
    }

    public String getAddress() {
        return address;
    }

    public String getProviderId() {
        return providerId;
    }

    public Status getStatus() {
        return status;
    }
}
