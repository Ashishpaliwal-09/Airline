package com.shree.airlines.repository;

import com.shree.airlines.entity.Flight;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FlightRepository extends JpaRepository<Flight, Long> {

	 

	List<Flight> findByDepartureLocationAndArrivalLocation(String departureLocation, String arrivalLocation);
  
}
