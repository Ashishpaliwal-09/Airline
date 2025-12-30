package com.shree.airlines.service;

import com.shree.airlines.entity.Flight;

import java.util.List;
import java.util.Optional;

public interface FlightService {
    Flight saveFlight(Flight flight);
    Optional<Flight> getFlightById(Long flightId);
    List<Flight> getAllFlights(Flight flight);
    void deleteFlight(Long flightId);
   
    List<Flight> searchFlights(String departureLocation,String arrivalLocation);
    	
}
