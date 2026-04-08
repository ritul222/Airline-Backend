package com.example.Airline.payload;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class FlightDTO {

    private Long id;

    @NotBlank(message = "Flight name cant be empty")
    private String flightName;

    @NotNull(message = "Arrival time cannot be null")
    private String arrivalTime;

    @NotNull(message = "Departure time cannot be null")
    private String departureTime;

    @NotBlank(message = "Source cannot be empty")
    private String source;

    @NotBlank(message = "Destination cannot be empty")
    private String destination;

    @NotNull(message = "Price cannot be null")
    @Positive(message = "Price must be greater than 0")
    private Double price;

    @NotBlank(message = "Carrier name cannot be empty")
    private String carrierName;
}