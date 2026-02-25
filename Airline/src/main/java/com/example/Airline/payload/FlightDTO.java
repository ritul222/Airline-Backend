package com.example.Airline.payload;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class FlightDTO {
    private Long id;
    private String flightName;
    private String arrivalTime;
    private String departureTime;
    private String source;
    private String destination;
    private double price;
    private String carrierName;
}
