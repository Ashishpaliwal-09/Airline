package com.shree.airlines.repository;

import com.shree.airlines.entity.CharterRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CharterRequestRepository extends JpaRepository<CharterRequest, Integer> {
    // You can add custom query methods here if needed
}
