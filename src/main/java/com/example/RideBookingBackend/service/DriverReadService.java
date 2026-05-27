package com.example.RideBookingBackend.service;

import com.example.RideBookingBackend.dtos.DriverResponseDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;


import java.util.List;
import java.util.Optional;

public interface DriverReadService {
    DriverResponseDTO getDriverById(Long id);

    List<DriverResponseDTO> getAllDrivers();

    Page<DriverResponseDTO> getAllDrivers(Pageable pageable);

    Optional<DriverResponseDTO> getDriverByEmail(String email);

    Optional<DriverResponseDTO> getDriverByPhoneNumber(String phone);

    List<DriverResponseDTO> getActiveDrivers();

    boolean driverExists(Long id);
}
