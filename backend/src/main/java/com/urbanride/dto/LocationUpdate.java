package com.urbanride.dto;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class LocationUpdate {
    private BigDecimal latitude;
    private BigDecimal longitude;

    public LocationUpdate() {}

    public LocationUpdate(BigDecimal latitude, BigDecimal longitude) {
        this.latitude = latitude;
        this.longitude = longitude;
    }
} 