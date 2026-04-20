package com.example.demo.infrastructure.adapter.in.rest;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;

@Schema(description = "Request payload to create a new booking")
public record BookingRequest(

        @Schema(description = "ID of the customer making the booking", example = "customer-123")
        @NotBlank(message = "Customer ID is required")
        String customerId,

        @Schema(description = "Type of service requested", example = "PLUMBING")
        @NotBlank(message = "Service type is required")
        String serviceType,

        @Schema(description = "Address where the service is needed", example = "12 Rue de Paris, 75001 Paris")
        @NotBlank(message = "Address is required")
        String address
) {}