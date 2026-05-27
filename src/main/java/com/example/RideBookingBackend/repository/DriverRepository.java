package com.example.RideBookingBackend.repository;

import com.example.RideBookingBackend.entities.Driver;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface DriverRepository extends JpaRepository<Driver , Long> {

    Optional<Driver> findByEmail(String email);

    Optional<Driver> findByPhoneNumber(String phoneNumber);

    List<Driver> findByIsActive();

    List<Driver> findByRatingGreaterThanEqual(Double rating);
}
