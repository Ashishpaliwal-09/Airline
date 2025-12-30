package com.shree.airlines.repository;

import com.shree.airlines.entity.Seat;


import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SeatRepository extends JpaRepository<Seat, Long> {

	List<Seat> findAvailableSeatsByFlight(Long flightId);
    // You can add custom query methods here if needed
}
