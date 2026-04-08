//Delete flight still needs to be added --satya to do it.
package com.example.Airline.controller;

import com.example.Airline.payload.FlightDTO;
import com.example.Airline.service.FlightService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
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
    public FlightDTO addFlight(@Valid @RequestBody FlightDTO dto) {
        return flightService.addFlight(dto);
    }

    @GetMapping("/{id}")
    public FlightDTO getFlightById(@PathVariable Long id) {
        return flightService.getFlightById(id);
    }


    @PutMapping("/{id}")
    public FlightDTO updateFlight(@PathVariable Long id,
                                  @Valid @RequestBody FlightDTO dto) {
        return flightService.updateFlight(id, dto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteFlightById(@PathVariable Long id) {
        flightService.deleteFlightById(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/search")
    public List<FlightDTO>searchFlights(@RequestParam String source, @RequestParam String destination)
    {
        return flightService.searchFlights(source,destination);
    }
}