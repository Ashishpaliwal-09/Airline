package com.shree.airlines.service.impl;

import com.shree.airlines.entity.User;
import com.shree.airlines.repository.UserRepository;
import com.shree.airlines.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    @Autowired
    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public User saveUser(User user) {
        return userRepository.save(user);
    }

    @Cacheable(value = "user", key = "#passengerid" )
    @Override
    public Optional<User> getUserById(Long passengerid) {
        return userRepository.findById(passengerid);
    }

    @Override
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    @Override
    public void deleteUser(Long passengerId) {
        userRepository.deleteById(passengerId);
    }
    
    @Override
    public User registerUser(User user) {
       
        return userRepository.save(user);
    }
    
}
