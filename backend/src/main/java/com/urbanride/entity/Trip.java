package com.urbanride.entity;

import lombok.Getter;
import lombok.Setter;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.DecimalMin;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@Entity
@Table(name = "trips")
public class Trip {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @ManyToOne
    @JoinColumn(name = "driver_id")
    private Driver driver;

    @NotNull
    private String pickupLocation;

    @NotNull
    private String destination;

    @DecimalMin("0.0")
    private BigDecimal pickupLatitude;

    @DecimalMin("0.0")
    private BigDecimal pickupLongitude;

    @DecimalMin("0.0")
    private BigDecimal destinationLatitude;

    @DecimalMin("0.0")
    private BigDecimal destinationLongitude;

    @NotNull
    @Enumerated(EnumType.STRING)
    private TripStatus status = TripStatus.REQUESTED;

    @NotNull
    @Enumerated(EnumType.STRING)
    private VehicleType requestedVehicleType;

    @DecimalMin("0.0")
    private BigDecimal fare;

    private String notes;

    private LocalDateTime requestedAt;
    private LocalDateTime acceptedAt;
    private LocalDateTime startedAt;
    private LocalDateTime completedAt;
    private LocalDateTime cancelledAt;

    private BigDecimal rating;
    private String review;

    private boolean paid = false;

    private String paymentMethod;

    // Constructors
    public Trip() {
        this.requestedAt = LocalDateTime.now();
    }

    public Trip(User user, String pickupLocation, String destination, 
                VehicleType requestedVehicleType) {
        this();
        this.user = user;
        this.pickupLocation = pickupLocation;
        this.destination = destination;
        this.requestedVehicleType = requestedVehicleType;
    }
} 