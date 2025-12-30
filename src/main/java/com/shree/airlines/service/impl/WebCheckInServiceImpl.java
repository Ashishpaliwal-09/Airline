package com.shree.airlines.service.impl;


import com.shree.airlines.entity.Baggage;
import com.shree.airlines.entity.BoardingPass;
import com.shree.airlines.entity.Flight;
import com.shree.airlines.entity.Seat;
import com.shree.airlines.entity.User;
import com.shree.airlines.entity.WebCheckIn;
import com.shree.airlines.repository.BaggageRepository;
import com.shree.airlines.repository.BoardingPassRepository;
import com.shree.airlines.repository.FlightRepository;
import com.shree.airlines.repository.SeatRepository;
import com.shree.airlines.repository.UserRepository;
import com.shree.airlines.repository.WebCheckInRepository;
import com.shree.airlines.service.WebCheckInService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class WebCheckInServiceImpl implements WebCheckInService {

    @Autowired
    private SeatRepository seatRepository;

    @Autowired
    private BaggageRepository baggageRepository;

    @Autowired
    private BoardingPassRepository boardingPassRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private FlightRepository flightRepository;

    @Autowired
    private WebCheckInRepository webCheckInRepository; // Inject WebCheckInRepository

    @Override
    public BoardingPass checkInPassenger(Long userId, Long flightId, List<Baggage> baggageList, Long seatId) {
        // Validate user
        User passenger = userRepository.findById(userId).orElseThrow(() -> new RuntimeException("User not found"));

        // Fetch flight by flightId
        Flight flight = flightRepository.findById(flightId).orElseThrow(() -> new RuntimeException("Flight not found"));

        // Update baggage status and save to the database
        for (Baggage baggage : baggageList) {
            baggage.setPassenger(passenger);
            baggage.setStatus("Checked-In");
            baggageRepository.save(baggage);
        }

        // Generate boarding pass
        Seat selectedSeat = seatRepository.findById(seatId).orElseThrow(() -> new RuntimeException("Seat not found"));
        BoardingPass boardingPass = new BoardingPass(passenger, flight, selectedSeat.getSeatNumber(), LocalDateTime.now().plusHours(1), "Gate A1", "QR_CODE_PLACEHOLDER", flight.getStatus());
        boardingPassRepository.save(boardingPass);

        // Update seat availability
        selectedSeat.setAvailable(false);
        selectedSeat.setBooking(null); // Clear booking
        seatRepository.save(selectedSeat);

        // Create WebCheckIn record
        WebCheckIn webCheckIn = new WebCheckIn(passenger, flight, "Checked-In", LocalDateTime.now(), baggageList.isEmpty() ? null : baggageList.get(0), baggageList.isEmpty() ? 0 : baggageList.get(0).getAdditionalFee());
        webCheckInRepository.save(webCheckIn);

        return boardingPass;
    }

    @Override
    public Seat selectSeat(Long userId, Long flightId, Long seatId) {
        // Fetch seat and update status
        Seat seat = seatRepository.findById(seatId).orElseThrow(() -> new RuntimeException("Seat not found"));
        seat.setAvailable(false);
        seat.setBooking(null); // Set to the corresponding booking if applicable
        return seatRepository.save(seat);
    }

    @Override
    public Baggage addAdditionalBaggage(Long userId, double weight, Double additionalFee) {
        // Create and save additional baggage
        User passenger = userRepository.findById(userId).orElseThrow(() -> new RuntimeException("User not found"));
        Baggage additionalBaggage = new Baggage(weight, passenger, "Checked-In", additionalFee);
        return baggageRepository.save(additionalBaggage);
    }

    @Override
    public List<Seat> getAvailableSeats(Long flightId) {
        // Fetch available seats for the flight
        return seatRepository.findAvailableSeatsByFlight(flightId);
    }

    public WebCheckIn createCheckIn(WebCheckIn webCheckIn) {
        // Save WebCheckIn record to the database
        return webCheckInRepository.save(webCheckIn);
    }

    @Override
    public List<WebCheckIn> getAllCheckIns() {
        // Get all records from the database
        return webCheckInRepository.findAll();
    }

    @Override
    public WebCheckIn getCheckInById(Long checkInId) {
        // Get a specific record by its ID
        return webCheckInRepository.findById(checkInId)
                .orElseThrow(() -> new RuntimeException("WebCheckIn record not found"));
    }
}
