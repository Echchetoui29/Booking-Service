package com.example.demo.infrastructure.adapter.in.rest;

import com.example.demo.application.command.CreateBookingCommand;
import com.example.demo.application.handler.CreateBookingCommandHandler;
import com.example.demo.domain.model.BookingId;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/bookings")
@Tag(name = "Bookings", description = "Operations related to booking management")
public class BookingController {

    private final CreateBookingCommandHandler createBookingCommandHandler;

    public BookingController(CreateBookingCommandHandler createBookingCommandHandler) {
        this.createBookingCommandHandler = createBookingCommandHandler;
    }

    @PostMapping
    @Operation(
            summary = "Create a new booking",
            description = "Creates a new booking and publishes a BookingRequested event"
    )
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Booking created successfully",
                    content = @Content(schema = @Schema(implementation = BookingResponse.class))),
            @ApiResponse(responseCode = "400", description = "Invalid request payload",
                    content = @Content(schema = @Schema(implementation = GlobalExceptionHandler.ErrorResponse.class))),
            @ApiResponse(responseCode = "500", description = "Internal server error",
                    content = @Content(schema = @Schema(implementation = GlobalExceptionHandler.ErrorResponse.class)))
    })
    public ResponseEntity<BookingResponse> createBooking(@Valid @RequestBody BookingRequest request) {
        // Handler generates its own BookingId internally — no need to pass one
        CreateBookingCommand command = new CreateBookingCommand(
                request.customerId(),
                request.serviceType(),
                request.address()
        );

        BookingId bookingId = createBookingCommandHandler.handle(command);

        BookingResponse response = new BookingResponse(
                bookingId.value().toString(),
                request.customerId(),
                request.serviceType(),
                request.address(),
                null,       // providerId — null at REQUESTED stage
                "REQUESTED" // initial status, hardcoded since handler only returns BookingId
        );

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/{bookingId}")
    @Operation(
            summary = "Get booking by ID",
            description = "Retrieves booking details by its unique identifier"
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Booking found",
                    content = @Content(schema = @Schema(implementation = BookingResponse.class))),
            @ApiResponse(responseCode = "404", description = "Booking not found",
                    content = @Content(schema = @Schema(implementation = GlobalExceptionHandler.ErrorResponse.class)))
    })
    public ResponseEntity<BookingResponse> getBooking(@PathVariable("bookingId") String bookingId) {
        // TODO: implement once query side is ready
        return ResponseEntity.status(HttpStatus.NOT_IMPLEMENTED).build();
    }
}