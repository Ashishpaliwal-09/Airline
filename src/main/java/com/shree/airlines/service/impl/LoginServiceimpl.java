package com.shree.airlines.service.impl;

import com.shree.airlines.entity.Admin;
import com.shree.airlines.entity.User;
import com.shree.airlines.repository.AdminRepository;
import com.shree.airlines.repository.UserRepository;
import com.shree.airlines.service.LoginService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class LoginServiceimpl implements LoginService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private AdminRepository adminRepository;

    // User login
    public User loginUser(String email, String password) {
        Optional<User> optionalUser = userRepository.findByEmail(email);
        if (optionalUser.isPresent()) {
            User user = optionalUser.get();
            // Check if the password matches (without encoding)
            if (user.getPassword().equals(password)) {
                return user; // Return user details on successful login
            }
        }
        return null; // Return null if login fails
    }

    // Admin login
    public Admin loginAdmin(String email, String password) {
        Optional<Admin> optionalAdmin = adminRepository.findByEmail(email);
        if (optionalAdmin.isPresent()) {
            Admin admin = optionalAdmin.get();
            // Check if the password matches (without encoding)
            if (admin.getPassword().equals(password)) {
                return admin; // Return admin details on successful login
            }
        }
        return null; // Return null if login fails
    }

    // General login method that checks for role
    public Object login(String email, String password) {
        User user = loginUser(email, password);
        if (user != null) {
            return user; // User is logged in successfully
        }

        Admin admin = loginAdmin(email, password);
        if (admin != null) {
            return admin; // Admin is logged in successfully
        }

        return null; // Login failed for both user and admin
    }
}
