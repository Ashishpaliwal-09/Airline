package com.shree.airlines.controller;

import com.shree.airlines.entity.Admin;
import com.shree.airlines.entity.User;
import com.shree.airlines.service.LoginService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/login")
public class LoginController {

    @Autowired
    private LoginService loginService;

    @PostMapping("/user")
    public ResponseEntity<?> loginUser(@RequestBody UserLoginRequest userLoginRequest) {
        try {
            User user = loginService.loginUser(userLoginRequest.getEmail(), userLoginRequest.getPassword());
            if (user != null) {
                return ResponseEntity.ok(user);
            } else {
                return ResponseEntity.status(401).body("Invalid email or password");
            }
        } catch (Exception e) {
            // Log the exception
            return ResponseEntity.status(500).body("An error occurred: " + e.getMessage());
        }
    }
    @PostMapping("/admin")
    public ResponseEntity<?> loginAdmin(@RequestBody AdminLoginRequest adminLoginRequest) {
        Admin admin = loginService.loginAdmin(adminLoginRequest.getEmail(), adminLoginRequest.getPassword());
        
        if (admin != null) {
            return ResponseEntity.ok(admin); // Return admin details or a success message
        } else {
            return ResponseEntity.status(401).body("Invalid email or password");
        }
    }
}

// DTO classes for the login requests
class UserLoginRequest {
    private String email;
    private String password;

    // Getters and Setters
    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}

class AdminLoginRequest {
    private String email;
    private String password;

    // Getters and Setters
    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
