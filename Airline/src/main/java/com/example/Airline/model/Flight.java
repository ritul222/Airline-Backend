//package com.example.Airline.model;
//
//import lombok.AllArgsConstructor;
//import lombok.Data;


package com.example.Airline.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "flights")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Flight {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;
        private String flightName;
        private String arrivalTime;
        private String departureTime;
        private String source;
        private String destination;
        private double price;
        private String carrierName;
}





















