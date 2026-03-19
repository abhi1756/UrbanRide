package com.urbanride.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.DecimalMin;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import java.math.BigDecimal;

@Entity
@Table(name = "cities")
@Getter
@Setter
@ToString
public class City {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)


    private Long id;

    @NotNull
    private String name;

    @NotNull
    private String state;

    @NotNull
    private String stateCode;

    @DecimalMin("0.0")
    private BigDecimal latitude;

    @DecimalMin("0.0")
    private BigDecimal longitude;

    private String timezone;
    private String postalCode;
    private String country = "India";
    private String countryCode = "IN";

    // Constructors
    public City() {}

    public City(String name, String state, String stateCode, BigDecimal latitude, BigDecimal longitude) {
        this.name = name;
        this.state = state;
        this.stateCode = stateCode;
        this.latitude = latitude;
        this.longitude = longitude;
    }
} 