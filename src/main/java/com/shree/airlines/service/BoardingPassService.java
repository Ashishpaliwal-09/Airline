package com.shree.airlines.service;

import com.shree.airlines.entity.BoardingPass;

import java.util.List;
import java.util.Optional;

public interface BoardingPassService {

    // Generate a boarding pass for a passenger
    BoardingPass generateBoardingPass(BoardingPass boardingPass);

    // Get boarding pass by ID
    Optional<BoardingPass> getBoardingPassById(Long boardingPassId);

    // Get all boarding passes for a user
    List<BoardingPass> getBoardingPassesByUser(Long passengerId);

    // Get all boarding passes for a flight
    List<BoardingPass> getBoardingPassesByFlight(Long flightId);

    // Update boarding pass status (e.g., checked-in, boarding, boarded)
    BoardingPass updateBoardingPassStatus(Long boardingPassId, String status);

    // Delete a boarding pass
    void deleteBoardingPass(Long boardingPassId);
}
