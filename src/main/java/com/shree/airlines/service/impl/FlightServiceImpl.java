package com.shree.airlines.service.impl;

import com.shree.airlines.entity.Flight;
import com.shree.airlines.repository.FlightRepository;
import com.shree.airlines.service.FlightService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class FlightServiceImpl implements FlightService {

    private final FlightRepository flightRepository;

    @Autowired
    public FlightServiceImpl(FlightRepository flightRepository) {
        this.flightRepository = flightRepository;
    }

    @Override
    public Flight saveFlight(Flight flight) {
        return flightRepository.save(flight);
    }

    @Override
    public Optional<Flight> getFlightById(Long flightId) {
        return flightRepository.findById(flightId);
    }

    @Override
    public List<Flight> getAllFlights(Flight flight) {
        return flightRepository.findAll();
    }

    @Override
    public void deleteFlight(Long flightId) {
        flightRepository.deleteById(flightId);
    }

    @Override
    public List<Flight> searchFlights(String departureLocation, String arrivalLocation) {
        return flightRepository.findByDepartureLocationAndArrivalLocation(departureLocation, arrivalLocation);
    }
    
    

}