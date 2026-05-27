package com.example.RideBookingBackend.repository;

import com.example.RideBookingBackend.entities.Passenger;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PassengerRepository extends JpaRepository<Passenger , Long> {

    Optional<Passenger> findByEmail(String email);

    Optional<Passenger> findByPhoneNumber(String phoneNumber);

    List<Passenger> findByIsActive(Boolean isActive);

    List<Passenger> findByWalletBalanceLessThan(Double balance);

}
