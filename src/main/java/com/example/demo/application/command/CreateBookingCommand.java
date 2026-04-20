package com.example.demo.application.command;

public record CreateBookingCommand(
        String customerId,
        String serviceType,
        String address
) {
}
