package com.example.RideBookingBackend.service;

import com.example.RideBookingBackend.dtos.DriverRequestDTO;
import com.example.RideBookingBackend.dtos.DriverResponseDTO;

public interface DriverWriteService {

    DriverResponseDTO createDriver(DriverRequestDTO dto);

    DriverResponseDTO updateDriver(Long id, DriverRequestDTO dto);

    boolean deleteDriver(Long id);

    DriverResponseDTO updateDriverStatus(Long id, boolean isActive);
}
