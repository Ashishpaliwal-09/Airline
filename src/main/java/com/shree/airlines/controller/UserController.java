package com.shree.airlines.controller;

import com.shree.airlines.entity.User;

import com.shree.airlines.service.UserService;
import com.shree.airlines.service.impl.UserServiceImpl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/user")
public class UserController {

    @Autowired
    private UserService userService;

    // Endpoint for user registration  
    @PostMapping("/register")
    public ResponseEntity<User> registerUser(@RequestBody User user) {
        System.out.println("Received user: " + user);
        User registeredUser = userService.saveUser(user);
        return new ResponseEntity<>(registeredUser, HttpStatus.CREATED);
    }

    // Endpoint to get all users
    @GetMapping
    public List<User> getAllUsers() {
        return userService.getAllUsers();
    }

    // Endpoint to get a user by ID
    @GetMapping("/{passengerId}")
    public ResponseEntity<User> getUserById(@PathVariable Long passengerId) {
        return userService.getUserById(passengerId)
                .map(user -> new ResponseEntity<>(user, HttpStatus.OK))
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    // Endpoint to delete a user by ID
    @DeleteMapping("/{passengerId}")
    public ResponseEntity<Void> deleteUser(@PathVariable Long passengerId) {
        userService.deleteUser(passengerId);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
