package com.example.RideBookingBackend.service;

import com.example.RideBookingBackend.dtos.RideRequestDTO;
import com.example.RideBookingBackend.dtos.RideResponseDTO;
import com.example.RideBookingBackend.enums.RideStatus;

public interface RideWriteService {
    
    RideResponseDTO createRide(RideRequestDTO dto);
    
    RideResponseDTO updateRide(Long id, RideRequestDTO dto);
    
    RideResponseDTO updateRideStatus(Long id, RideStatus status);
    
    RideResponseDTO cancelRide(Long id);
    
    boolean deleteRide(Long id);
}