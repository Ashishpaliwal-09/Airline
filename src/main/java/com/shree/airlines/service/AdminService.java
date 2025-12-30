package com.shree.airlines.service;

import com.shree.airlines.entity.Admin;

import java.util.List;
import java.util.Optional;

public interface AdminService {
    
    // Save or create an admin (this handles both create and update)
    Admin saveAdmin(Admin admin);
    
    // Get an admin by ID
    Optional<Admin> getAdminById(Long adminId);
    
    // Get all admins
    List<Admin> getAllAdmins();
    
    // Delete an admin by ID
    void deleteAdmin(Long adminId);
    
    // Approve a flight
    void approveFlight(Long flightId);
    
    // Reject a flight
    void rejectFlight(Long flightId);
}
