package com.shree.airlines.service;

import com.shree.airlines.entity.Seat;

import java.util.List;
import java.util.Optional;

public interface SeatService {
    
    // Save a seat
    Seat saveSeat(Seat seat);
    
    // Get a seat by ID
    Optional<Seat> getSeatById(Long seatId);
    
    // Get all available seats for a specific flight
    List<Seat> getAvailableSeatsByFlight(Long flightId);
    
    // Update seat availability
    Seat updateSeatAvailability(Long seatId, boolean isAvailable);
    
    // Mark seat as paid for web check-in
    Seat markSeatAsPaid(Long seatId, double seatCost);
    
    // Get all seats
    List<Seat> getAllSeats();
    
    // Delete a seat
    void deleteSeat(Long seatId);
}
