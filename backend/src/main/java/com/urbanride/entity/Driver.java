package com.urbanride.entity;

import lombok.Getter;
import lombok.Setter;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import com.fasterxml.jackson.annotation.JsonIgnore;

import java.math.BigDecimal;
import java.util.HashSet;
import java.util.Set;

@Getter
@Setter
@Entity
@Table(name = "drivers")
public class Driver {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @OneToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;
    
    @NotBlank
    private String licenseNumber;
    
    @NotNull
    @Enumerated(EnumType.STRING)
    private VehicleType vehicleType;
    
    @NotBlank
    private String vehicleModel;
    
    @NotBlank
    private String vehicleColor;
    
    @NotBlank
    private String licensePlate;
    
    @NotNull
    @Enumerated(EnumType.STRING)
    private DriverStatus status = DriverStatus.OFFLINE;
    
    private BigDecimal currentLatitude;
    
    private BigDecimal currentLongitude;
    
    private BigDecimal rating = BigDecimal.ZERO;
    
    private Integer totalRides = 0;
    
    @OneToMany(mappedBy = "driver", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JsonIgnore
    private Set<Trip> trips = new HashSet<>();
    
    private boolean isVerified = false;
    
    private boolean isAvailable = false;
    
    // Constructors
    public Driver() {}
    
    public Driver(User user, String licenseNumber, VehicleType vehicleType, 
                  String vehicleModel, String vehicleColor, String licensePlate) {
        this.user = user;
        this.licenseNumber = licenseNumber;
        this.vehicleType = vehicleType;
        this.vehicleModel = vehicleModel;
        this.vehicleColor = vehicleColor;
        this.licensePlate = licensePlate;
    }
} 