package com.shree.airlines.repository;

import com.shree.airlines.entity.Baggage;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BaggageRepository extends JpaRepository<Baggage, Long> {
    // You can add custom query methods here if needed
}
