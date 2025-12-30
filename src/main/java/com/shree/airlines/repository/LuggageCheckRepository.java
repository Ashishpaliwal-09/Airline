package com.shree.airlines.repository;

import com.shree.airlines.entity.LuggageCheck;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LuggageCheckRepository extends JpaRepository<LuggageCheck, Long> {
    // You can add custom query methods here if needed
}
