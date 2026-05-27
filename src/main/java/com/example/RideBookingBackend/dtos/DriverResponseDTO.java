package com.example.RideBookingBackend.dtos;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DriverResponseDTO {
    private Long id;
    private String name;
    private String email;
    private String phoneNumber;
    private String licenseNumber;
    private String vehicleNumber;
    private String vehicleType;
    private Boolean isActive;
    private Double rating;
    private Integer totalRides;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
