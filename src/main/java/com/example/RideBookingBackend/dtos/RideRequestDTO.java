package com.example.RideBookingBackend.dtos;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RideRequestDTO {

    @NotNull(message = "Passenger ID is required")
    private Long passengerId;

    private Long driverId;

    @NotBlank(message = "Pickup location is required")
    private String pickupLocation;

    @NotBlank(message = "Dropoff location is required")
    private String dropoffLocation;

    @Positive(message = "Distance must be greater than zero")
    @NotNull(message = "Distance is required")
    private Double distance;

    @NotBlank(message = "Payment method is required")
    private String paymentMethod;
}
