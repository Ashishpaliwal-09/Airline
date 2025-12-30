package com.shree.airlines.service;

import com.shree.airlines.entity.User;

import java.util.List;
import java.util.Optional;

public interface UserService {
	
    User saveUser(User user);
    Optional<User> getUserById(Long passengerId);
    List<User> getAllUsers();
    void deleteUser(Long passengerId);
	User registerUser(User user);
	
}
