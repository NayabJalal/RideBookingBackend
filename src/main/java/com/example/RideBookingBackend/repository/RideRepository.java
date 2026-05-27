package com.example.RideBookingBackend.repository;

import com.example.RideBookingBackend.entities.Ride;
import com.example.RideBookingBackend.enums.RideStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RideRepository extends JpaRepository<Ride , Long> {

    List<Ride> findByStatus(RideStatus status);

    List<Ride> findByDriverId(Long driverId);

    List<Ride> findByPassengerId(Long passengerId);

    List<Ride> findByPassengerIdAndStatus(Long passengerId, RideStatus status);

    List<Ride> findByDriverIdAndStatus(Long driverId, RideStatus status);
}
