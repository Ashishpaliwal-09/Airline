package com.shree.airlines.service.impl;

import com.shree.airlines.entity.Seat;
import com.shree.airlines.repository.SeatRepository;
import com.shree.airlines.service.SeatService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class SeatServiceImpl implements SeatService {

    private final SeatRepository seatRepository;

    @Autowired
    public SeatServiceImpl(SeatRepository seatRepository) {
        this.seatRepository = seatRepository;
    }

    // Save a seat
    @Override
    public Seat saveSeat(Seat seat) {
        return seatRepository.save(seat);
    }

    // Get a seat by ID
    @Override
    public Optional<Seat> getSeatById(Long seatId) {
        return seatRepository.findById(seatId);
    }

    // Get all available seats for a specific flight
    @Override
    public List<Seat> getAvailableSeatsByFlight(Long flightId) {
        return seatRepository.findAvailableSeatsByFlight(flightId);
    }

    // Update seat availability
    @Override
    public Seat updateSeatAvailability(Long seatId, boolean isAvailable) {
        Optional<Seat> seat = seatRepository.findById(seatId);
        if (seat.isPresent()) {
            seat.get().setAvailable(isAvailable);
            return seatRepository.save(seat.get());
        }
        return null; // Handle if seat is not found
    }

    // Mark seat as paid for web check-in
    @Override
    public Seat markSeatAsPaid(Long seatId, double seatCost) {
        Optional<Seat> seat = seatRepository.findById(seatId);
        if (seat.isPresent()) {
            seat.get().setPaidSeat(true);
            seat.get().setCost(seatCost);
            return seatRepository.save(seat.get());
        }
        return null; // Handle if seat is not found
    }

    // Get all seats
    @Override
    public List<Seat> getAllSeats() {
        return seatRepository.findAll();
    }

    // Delete a seat
    @Override
    public void deleteSeat(Long seatId) {
        seatRepository.deleteById(seatId);
    }
}
