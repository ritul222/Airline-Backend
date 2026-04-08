package com.example.Airline.service;

import com.example.Airline.Repository.FlightRepository;
import com.example.Airline.model.Flight;
import com.example.Airline.payload.FlightDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class FlightService {


    @Autowired
    private FlightRepository flightRepository;

    public List<FlightDTO> getAllFlights() {
        return flightRepository.findAll()
                .stream()
                .map(flight -> new FlightDTO(
                        flight.getId(),
                        flight.getFlightName(),
                        flight.getArrivalTime(),
                        flight.getDepartureTime(),
                        flight.getSource(),
                        flight.getDestination(),
                        flight.getPrice(),
                        flight.getCarrierName()
                )).toList();
    }

    public FlightDTO addFlight(FlightDTO dto) {
        Flight flight=new Flight();

        flight.setFlightName(dto.getFlightName());
        flight.setArrivalTime(dto.getArrivalTime());
        flight.setDepartureTime(dto.getDepartureTime());
        flight.setSource(dto.getSource());
        flight.setDestination(dto.getDestination());
        flight.setPrice(dto.getPrice());
        flight.setCarrierName(dto.getCarrierName());

        Flight savedFlight=flightRepository.save(flight);
        return new FlightDTO(
                savedFlight.getId(),
                savedFlight.getFlightName(),
                savedFlight.getArrivalTime(),
                savedFlight.getDepartureTime(),
                savedFlight.getSource(),
                savedFlight.getDestination(),
                savedFlight.getPrice(),
                savedFlight.getCarrierName()
        );


    }

    public FlightDTO getFlightById(Long id) {
        Flight flight=flightRepository.findById(id)
                .orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Flight not fount with "+ id));
        return new FlightDTO(
                flight.getId(),
                flight.getFlightName(),
                flight.getArrivalTime(),
                flight.getDepartureTime(),
                flight.getSource(),
                flight.getDestination(),
                flight.getPrice(),
                flight.getCarrierName()
        );
    }

    public FlightDTO updateFlight(Long id, FlightDTO dto) {
        Flight existingFlight=flightRepository.findById(id)
                .orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Flight Not found with the given id "+id));
        existingFlight.setFlightName(dto.getFlightName());
        existingFlight.setArrivalTime(dto.getArrivalTime());
        existingFlight.setDepartureTime(dto.getDepartureTime());
        existingFlight.setSource(dto.getSource());
        existingFlight.setDestination(dto.getDestination());
        existingFlight.setPrice(dto.getPrice());
        existingFlight.setCarrierName(dto.getCarrierName());
        Flight updatedFlight=flightRepository.save(existingFlight);
        return new FlightDTO(
                updatedFlight.getId(),
                updatedFlight.getFlightName(),
                updatedFlight.getArrivalTime(),
                updatedFlight.getDepartureTime(),
                updatedFlight.getSource(),
                updatedFlight.getDestination(),
                updatedFlight.getPrice(),
                updatedFlight.getCarrierName()
                );
    }

    public void deleteFlightById(Long id) {
        Flight flight=flightRepository.findById(id)
                .orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Flight not found with given ID"+id));
        flightRepository.deleteById(id);
    }

    public List<FlightDTO> searchFlights(String source, String destination) {

        List<Flight> flights = flightRepository
                .findBySourceIgnoreCaseAndDestinationIgnoreCase(source, destination);

        if (flights.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No flights found");
        }

        return flights.stream()
                .map(flight -> new FlightDTO(
                        flight.getId(),
                        flight.getFlightName(),
                        flight.getArrivalTime(),
                        flight.getDepartureTime(),
                        flight.getSource(),
                        flight.getDestination(),
                        flight.getPrice(),
                        flight.getCarrierName()
                ))
                .toList();
    }
}