package com.example.RideBookingBackend.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import java.time.LocalDateTime;

@Entity
@Data
@Table(name = "drivers")
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Passenger {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Passenger name is required")
    @Size(min = 2, max = 100, message = "Passenger name must be between 2 and 100 characters")
    private String name;

    @Email(message = "Email should be valid")
    @NotBlank(message = "Email is required")
    @Column(unique = true, nullable = false)
    private String email;

    @NotBlank(message = "Phone number is required")
    @Column(unique = true, nullable = false)
    private String phoneNumber;

    @Column(name = "is_active" , columnDefinition = "boolean default true")
    private Boolean isActive = true;

    @Min(0) @Max(5)
    @Column(name = "rating", columnDefinition = "double default 5.0")
    private Double rating;

    @Column(name = "total_rides", columnDefinition = "integer default 0")
    private Integer totalRides = 0;

    @Min(value = 0, message = "Wallet balance cannot be negative")
    @Column(name = "wallet_balance", columnDefinition = "double default 0.0")
    private Double walletBalance;

    private String emergencyContact;

    @CreationTimestamp
    @Column(updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    private LocalDateTime updatedAt;
}
