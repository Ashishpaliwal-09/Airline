package com.shree.airlines.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.shree.airlines.entity.WebCheckIn;

public interface WebCheckInRepository extends JpaRepository<WebCheckIn, Long> {

}
