package com.shree.airlines.controller;

import com.shree.airlines.entity.Admin;

import com.shree.airlines.service.AdminService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.*;
import java.util.Optional;

@RestController
@RequestMapping("/api/admins")
public class AdminController {

    private final AdminService adminService;

    @Autowired
    public AdminController(AdminService adminService) {
        this.adminService = adminService;
    }

    // Create a new admin
    @PostMapping
    public ResponseEntity<Admin> createAdmin(@RequestBody Admin admin) {
        Admin newAdmin = adminService.saveAdmin(admin);
        return new ResponseEntity<>(newAdmin, HttpStatus.CREATED);
    }

    // Get admin by ID
  
    @GetMapping("/{id}")
    public ResponseEntity<Map<String, Object>> getAdminById(@PathVariable Long id) {
        Optional<Admin> adminOpt = adminService.getAdminById(id);
        if (!adminOpt.isPresent()) {
            return ResponseEntity.notFound().build();
        }

        Admin admin = adminOpt.get();
        Map<String, Object> response = new HashMap<>();
        response.put("adminId", admin.getAdminId());
        response.put("name", admin.getName());
        response.put("email", admin.getEmail());
        response.put("role", admin.getRole());

        return ResponseEntity.ok(response);
    }
    // Get all admins
    @GetMapping
    public ResponseEntity<List<Admin>> getAllAdmins() {
        List<Admin> admins = adminService.getAllAdmins();
        return new ResponseEntity<>(admins, HttpStatus.OK);
    }

    // Update an admin
    @PutMapping("/{id}")
    public ResponseEntity<Admin> updateAdmin(@PathVariable Long id, @RequestBody Admin adminDetails) {
        Optional<Admin> adminData = adminService.getAdminById(id);
        if (adminData.isPresent()) {
            Admin updatedAdmin = adminData.get();
            updatedAdmin.setName(adminDetails.getName());
            updatedAdmin.setEmail(adminDetails.getEmail());
            // Add any other fields you want to update
            return new ResponseEntity<>(adminService.saveAdmin(updatedAdmin), HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    // Delete an admin by ID
    @DeleteMapping("/{id}")
    public ResponseEntity<HttpStatus> deleteAdmin(@PathVariable Long id) {
        try {
            adminService.deleteAdmin(id);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    // Approve a flight
    @PostMapping("/approveFlight/{flightId}")
    public ResponseEntity<String> approveFlight(@PathVariable Long flightId) {
        try {
            adminService.approveFlight(flightId);
            return new ResponseEntity<>("Flight approved successfully", HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
        }
    }

    // Reject a flight
    @PostMapping("/rejectFlight/{flightId}")
    public ResponseEntity<String> rejectFlight(@PathVariable Long flightId) {
        try {
            adminService.rejectFlight(flightId);
            return new ResponseEntity<>("Flight rejected successfully", HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
        }
    }
}
