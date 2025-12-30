package com.shree.airlines.service.impl;

import com.shree.airlines.entity.BoardingPass;
import com.shree.airlines.repository.BoardingPassRepository;
import com.shree.airlines.repository.UserRepository;
import com.shree.airlines.service.BoardingPassService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BoardingPassServiceImpl implements BoardingPassService {

    private final BoardingPassRepository boardingPassRepository;

    @Autowired
    public BoardingPassServiceImpl(BoardingPassRepository boardingPassRepository) {
        this.boardingPassRepository = boardingPassRepository;
    }
    
    @Autowired
    private UserRepository userRepository;
    
    // Generate a boarding pass
    @Override
    public BoardingPass generateBoardingPass(BoardingPass boardingPass) {
        return boardingPassRepository.save(boardingPass);
    }

    // Get boarding pass by ID
    @Override
    public Optional<BoardingPass> getBoardingPassById(Long boardingPassId) {
        return boardingPassRepository.findById(boardingPassId);
    }

  

    // Update boarding pass status
    @Override
    public BoardingPass updateBoardingPassStatus(Long boardingPassId, String status) {
        Optional<BoardingPass> boardingPass = boardingPassRepository.findById(boardingPassId);
        if (boardingPass.isPresent()) {
            boardingPass.get().setStatus(status);
            return boardingPassRepository.save(boardingPass.get());
        }
        return null; // Handle if boarding pass is not found
    }

    @Override
    public void deleteBoardingPass(Long boardingPassId) {
        Optional<BoardingPass> boardingPass = boardingPassRepository.findById(boardingPassId);
        if (boardingPass.isPresent()) {
            boardingPassRepository.deleteById(boardingPassId);
        } else {
            throw new RuntimeException("Boarding Pass not found for ID: " + boardingPassId);
        }
    }

	@Override
	public List<BoardingPass> getBoardingPassesByFlight(Long flightId) {
		// TODO Auto-generated method stub
	 return boardingPassRepository.findByFlight_FlightId(flightId);
	}

	
	@Override
	public List<BoardingPass> getBoardingPassesByUser(Long passengerId) {
	    return boardingPassRepository.findByPassenger_PassengerId(passengerId);
	}


}