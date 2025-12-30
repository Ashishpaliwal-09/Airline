package com.shree.airlines.controller;

import com.shree.airlines.entity.Baggage;
import com.shree.airlines.entity.BoardingPass;
import com.shree.airlines.entity.Seat;
import com.shree.airlines.entity.WebCheckIn;
import com.shree.airlines.service.WebCheckInService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/web-checkin")
public class WebCheckInController {

    @Autowired
    private WebCheckInService webCheckInService;

    // Endpoint to perform web check-in for a passenger
    @PostMapping("/checkin")
    public ResponseEntity<BoardingPass> checkInPassenger(
            @RequestParam Long userId,
            @RequestParam Long flightId,
            @RequestBody List<Baggage> baggageList,
            @RequestParam Long seatId) {

        BoardingPass boardingPass = webCheckInService.checkInPassenger(userId, flightId, baggageList, seatId);
        return new ResponseEntity<>(boardingPass, HttpStatus.CREATED);
    }

    // Endpoint to select a seat for a passenger
    @PostMapping("/select-seat")
    public ResponseEntity<Seat> selectSeat(
            @RequestParam Long userId,
            @RequestParam Long flightId,
            @RequestParam Long seatId) {

        Seat selectedSeat = webCheckInService.selectSeat(userId, flightId, seatId);
        return new ResponseEntity<>(selectedSeat, HttpStatus.OK);
    }

    // Endpoint to add additional baggage
    @PostMapping("/add-baggage")
    public ResponseEntity<Baggage> addAdditionalBaggage(
            @RequestParam Long userId,
            @RequestParam double weight,
            @RequestParam Double additionalFee) {

        Baggage baggage = webCheckInService.addAdditionalBaggage(userId, weight, additionalFee);
        return new ResponseEntity<>(baggage, HttpStatus.CREATED);
    }
    // Endpoint to create a WebCheckIn record
    @PostMapping("/create")
    public ResponseEntity<WebCheckIn> createCheckIn(@RequestBody WebCheckIn webCheckIn) {
        WebCheckIn createdCheckIn = webCheckInService.createCheckIn(webCheckIn);
        return new ResponseEntity<>(createdCheckIn, HttpStatus.CREATED);
    }

    // Endpoint to get all WebCheckIn records
    @GetMapping("/all")
    public ResponseEntity<List<WebCheckIn>> getAllCheckIns() {
        List<WebCheckIn> checkIns = webCheckInService.getAllCheckIns();
        return new ResponseEntity<>(checkIns, HttpStatus.OK);
    }

    // Endpoint to get a specific WebCheckIn record by ID
    @GetMapping("/{checkInId}")
    public ResponseEntity<WebCheckIn> getCheckInById(@PathVariable Long checkInId) {
        WebCheckIn webCheckIn = webCheckInService.getCheckInById(checkInId);
        return new ResponseEntity<>(webCheckIn, HttpStatus.OK);
    }
}
