package com.shree.airlines.controller;


import com.shree.airlines.entity.Seat;
import com.shree.airlines.entity.seatnotfoundex;
import com.shree.airlines.service.SeatService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/seats")
public class SeatController {

    private final SeatService seatService;

    @Autowired
    public SeatController(SeatService seatService) {
        this.seatService = seatService;
    }

    // Save a new seat
    @PostMapping
    public ResponseEntity<Seat> saveSeat(@RequestBody Seat seat) {
        Seat savedSeat = seatService.saveSeat(seat);
        return ResponseEntity.ok(savedSeat);
    }

    // Get seat by ID
    @GetMapping("/{seatId}")
    public ResponseEntity<Seat> getSeatById(@PathVariable Long seatId) {
    	
        Optional<Seat> seat = seatService.getSeatById(seatId);
        return seat.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    // Get all available seats for a specific flight
    @GetMapping("/available/{flightId}")
    public ResponseEntity<List<Seat>> getAvailableSeatsByFlight(@PathVariable Long flightId) {
        List<Seat> availableSeats = seatService.getAvailableSeatsByFlight(flightId);
        return ResponseEntity.ok(availableSeats);
    }

    // Update seat availability
    @PutMapping("/{seatId}/availability")
    public ResponseEntity<Seat> updateSeatAvailability(
            @PathVariable Long seatId,
            @RequestParam boolean isAvailable) {
        Seat updatedSeat = seatService.updateSeatAvailability(seatId, isAvailable);
        if (updatedSeat != null) {
            return ResponseEntity.ok(updatedSeat);
        }
        return ResponseEntity.notFound().build();
    }

    // Mark seat as paid
    @PutMapping("/{seatId}/paid")
    public ResponseEntity<Seat> markSeatAsPaid(
            @PathVariable Long seatId,
            @RequestParam double seatCost) {
        Seat updatedSeat = seatService.markSeatAsPaid(seatId, seatCost);
        if (updatedSeat != null) {
            return ResponseEntity.ok(updatedSeat);
        }
        return ResponseEntity.notFound().build();
    }

    // Get all seats
    @GetMapping
    public ResponseEntity<List<Seat>> getAllSeats() {
        List<Seat> seats = seatService.getAllSeats();
        return ResponseEntity.ok(seats);
    }

    // Delete a seat
    @DeleteMapping("/{seatId}")
    public ResponseEntity<Void> deleteSeat(@PathVariable Long seatId) {
        seatService.deleteSeat(seatId);
        return ResponseEntity.noContent().build();
    }
}
