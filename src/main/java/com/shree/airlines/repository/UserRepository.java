package com.shree.airlines.repository;

import com.shree.airlines.entity.User;


import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

	Optional<User> findByEmail(String email);
    // You can add custom query methods here if needed
}
