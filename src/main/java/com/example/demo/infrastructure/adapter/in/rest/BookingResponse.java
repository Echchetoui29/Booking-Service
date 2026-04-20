package com.example.demo.infrastructure.adapter.in.rest;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Response payload after creating a booking")
public record BookingResponse(

        @Schema(description = "Unique booking ID", example = "550e8400-e29b-41d4-a716-446655440000")
        String bookingId,

        @Schema(description = "ID of the customer", example = "customer-123")
        String customerId,

        @Schema(description = "Type of service requested", example = "PLUMBING")
        String serviceType,

        @Schema(description = "Address where the service is needed", example = "12 Rue de Paris, 75001 Paris")
        String address,

        @Schema(description = "ID of the assigned provider, null if not yet assigned", example = "provider-789")
        String providerId,

        @Schema(description = "Current status of the booking", example = "REQUESTED")
        String status
) {}