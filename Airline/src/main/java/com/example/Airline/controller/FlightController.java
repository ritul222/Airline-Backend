package com.example.Airline.controller;

import com.example.Airline.payload.FlightDTO;
import com.example.Airline.service.FlightService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/flights")
public class FlightController {

    @Autowired
    private FlightService flightService;

    @GetMapping
    public List<FlightDTO> getAllFlights() {
        return flightService.getAllFlights();
    }

    @PostMapping
    public FlightDTO addFlight(@RequestBody FlightDTO dto) {
        return flightService.addFlight(dto);
    }
    @GetMapping("/{id}")
    public FlightDTO getFlightById( @PathVariable Long id)
    {
         return flightService.getFlightById(id);
    }
    @PutMapping("/{id}")
    public FlightDTO updateFlight(@PathVariable Long id,
                                  @RequestBody FlightDTO dto) {
        return flightService.updateFlight(id, dto);
    }
}