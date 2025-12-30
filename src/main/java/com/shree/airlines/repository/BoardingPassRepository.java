package com.shree.airlines.repository;

import com.shree.airlines.entity.BoardingPass;
import com.shree.airlines.entity.Flight;
import com.shree.airlines.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BoardingPassRepository extends JpaRepository<BoardingPass, Long> {

    // Find all boarding passes by passenger (user)
	List<BoardingPass> findByPassenger_PassengerId(Long passengerId);


    // Find all boarding passes by flight
    List<BoardingPass> findByFlight(Flight flight);

	

	

	List<BoardingPass> findByFlight_FlightId(Long flightId);
}
