package com.example.RideBookingBackend.service;

import com.example.RideBookingBackend.dtos.RideResponseDTO;
import com.example.RideBookingBackend.enums.RideStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface RideReadService {

    RideResponseDTO getRideById(Long id);

    List<RideResponseDTO> getAllRides();

    Page<RideResponseDTO> getAllRides(Pageable pageable);

    List<RideResponseDTO> getRidesByDriver(Long driverId);

    List<RideResponseDTO> getRidesByPassenger(Long passengerId);

    List<RideResponseDTO> getRidesByStatus(RideStatus status);

    boolean rideExists(Long id);
}
