package com.urbanride.dto;

import com.urbanride.entity.VehicleType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class TripRequest {
    @NotBlank(message = "Pickup location is required")
    private String pickupLocation;
    
    @NotBlank(message = "Destination is required")
    private String destination;
    
    private BigDecimal pickupLatitude;
    
    private BigDecimal pickupLongitude;
    
    private BigDecimal destinationLatitude;
    
    private BigDecimal destinationLongitude;
    
    @NotNull(message = "Vehicle type is required")
    private VehicleType vehicleType;
    
    private String notes;
    
    private BigDecimal tolls;
    
    private String paymentMethod;
    
    // Constructors
    public TripRequest() {}
    
    public TripRequest(String pickupLocation, String destination, VehicleType vehicleType) {
        this.pickupLocation = pickupLocation;
        this.destination = destination;
        this.vehicleType = vehicleType;
    }
} 