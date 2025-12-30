package com.shree.airlines.controller;


import com.shree.airlines.entity.BoardingPass;
import com.shree.airlines.service.BoardingPassService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/boarding-passes")
public class BoardingPassController {

    private final BoardingPassService boardingPassService;

    @Autowired
    public BoardingPassController(BoardingPassService boardingPassService) {
        this.boardingPassService = boardingPassService;
    }

    // Generate a boarding pass for a passenger
    @PostMapping
    public ResponseEntity<BoardingPass> createBoardingPass(@RequestBody BoardingPass boardingPass) {
        BoardingPass createdBoardingPass = boardingPassService.generateBoardingPass(boardingPass);
        return new ResponseEntity<>(createdBoardingPass, HttpStatus.CREATED);
    }

    // Get boarding pass by ID
    @GetMapping("/{boardingPassId}")
    public ResponseEntity<BoardingPass> getBoardingPassById(@PathVariable Long boardingPassId) {
        Optional<BoardingPass> boardingPass = boardingPassService.getBoardingPassById(boardingPassId);
        return boardingPass.map(ResponseEntity::ok)
                           .orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND).build());
    }

    // Get all boarding passes for a specific flight
    @GetMapping("/flight/{flightId}")
    public ResponseEntity<List<BoardingPass>> getBoardingPassesByFlight(@PathVariable Long flightId) {
        List<BoardingPass> boardingPasses = boardingPassService.getBoardingPassesByFlight(flightId);
        if (boardingPasses.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(boardingPasses);
        }
        return ResponseEntity.ok(boardingPasses);
    }
    
    @GetMapping("/user/{passengerId}")
    public ResponseEntity<List<BoardingPass>> getBoardingPassesByUser(@PathVariable Long passengerId) {
        List<BoardingPass> boardingPasses = boardingPassService.getBoardingPassesByUser(passengerId);
        if (boardingPasses.isEmpty()) {
            return ResponseEntity.noContent().build();  // Return 204 No Content if no boarding passes found
        }
        return ResponseEntity.ok(boardingPasses);  // Return 200 OK with the list of boarding passes
    }
    @PutMapping("/{boardingPassId}/status")
    public ResponseEntity<BoardingPass> updateBoardingPassStatus(
            @PathVariable Long boardingPassId, @RequestParam String status) {
        BoardingPass updatedBoardingPass = boardingPassService.updateBoardingPassStatus(boardingPassId, status);
        if (updatedBoardingPass == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.ok(updatedBoardingPass);
    }

    // Delete a boarding pass by ID
    @DeleteMapping("/{boardingPassId}")
    public ResponseEntity<Void> deleteBoardingPass(@PathVariable Long boardingPassId) {
        try {
            boardingPassService.deleteBoardingPass(boardingPassId);
            return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

}
