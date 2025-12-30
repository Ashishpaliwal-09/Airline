package com.shree.airlines.service;

import com.shree.airlines.entity.Baggage;
import com.shree.airlines.entity.BoardingPass;
import com.shree.airlines.entity.Seat;
import com.shree.airlines.entity.WebCheckIn;

import java.util.List;

public interface WebCheckInService {

    // Perform web check-in for a passenger
    BoardingPass checkInPassenger(Long userId, Long flightId, List<Baggage> baggageList, Long seatId);

    // Select a seat for the passenger
    Seat selectSeat(Long userId, Long flightId, Long seatId);

    // Add additional baggage with extra fees
    Baggage addAdditionalBaggage(Long userId, double weight, Double additionalFee);

    // Get available seats for a flight
    List<Seat> getAvailableSeats(Long flightId);
    
    WebCheckIn createCheckIn(WebCheckIn webCheckIn);
    List<WebCheckIn> getAllCheckIns();
    WebCheckIn getCheckInById(Long checkInId);
}
