package com.example.RideBookingBackend.service;

import com.example.RideBookingBackend.dtos.PassengerRequestDTO;
import com.example.RideBookingBackend.dtos.PassengerResponseDTO;

public interface PassengerWriteService {
    PassengerResponseDTO createPassenger(PassengerRequestDTO dto);

    PassengerResponseDTO updatePassenger(Long id, PassengerRequestDTO dto);

    boolean deletePassenger(Long id);

    PassengerResponseDTO updatePassengerStatus(Long id, boolean isActive);

    PassengerResponseDTO updateWalletBalance(Long id, Double amount);
}
