package com.example.RideBookingBackend.dtos;

import com.example.RideBookingBackend.enums.RideStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RideResponseDTO {
    private Long id;
    private Long driverId;
    private Long passengerId;
    private String pickupLocation;
    private String dropoffLocation;
    private RideStatus status;
    private Double distance;
    private Double baseFare;
    private Double totalFare;
    private String paymentMethod;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
