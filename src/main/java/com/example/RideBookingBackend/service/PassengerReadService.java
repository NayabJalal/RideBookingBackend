package com.example.RideBookingBackend.service;

import com.example.RideBookingBackend.dtos.PassengerResponseDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

public interface PassengerReadService {

    PassengerResponseDTO getPassengerById(Long id);

    List<PassengerResponseDTO> getAllPassengers();

    Page<PassengerResponseDTO> getAllPassengers(Pageable pageable);

    Optional<PassengerResponseDTO> getPassengerByEmail(String email);

    Optional<PassengerResponseDTO> getPassengerByPhoneNumber(String phone);

    List<PassengerResponseDTO> getActivePassengers();

    boolean passengerExists(Long id);
}
