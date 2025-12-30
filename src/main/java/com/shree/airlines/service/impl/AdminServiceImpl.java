package com.shree.airlines.service.impl;

import com.shree.airlines.entity.Admin;
import com.shree.airlines.entity.Flight;
import com.shree.airlines.repository.AdminRepository;
import com.shree.airlines.repository.FlightRepository;
import com.shree.airlines.service.AdminService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AdminServiceImpl implements AdminService {

    private final AdminRepository adminRepository;
    private final FlightRepository flightRepository;

    @Autowired
    public AdminServiceImpl(AdminRepository adminRepository, FlightRepository flightRepository) {
        this.adminRepository = adminRepository;
        this.flightRepository = flightRepository;
    }

    @Override
    public Admin saveAdmin(Admin admin) {
        return adminRepository.save(admin);
    }
    @Override
    public Optional<Admin> getAdminById(Long adminId) {
        return adminRepository.findById(adminId);
    }
    @Override
    public List<Admin> getAllAdmins() {
        return adminRepository.findAll();
    }
    @Override
    public void deleteAdmin(Long adminId) {
        Optional<Admin> admin = adminRepository.findById(adminId);
        if (admin.isPresent()) {
            adminRepository.delete(admin.get());
        } else {
            throw new RuntimeException("Admin not found with ID: " + adminId);
        }
    }
    @Override
    public void approveFlight(Long flightId) {
        Optional<Flight> flight = flightRepository.findById(flightId);
        if (flight.isPresent()) {
            Flight existingFlight = flight.get();
            existingFlight.setStatus("Approved");
            flightRepository.save(existingFlight);
        } else {
            throw new RuntimeException("Flight not found with ID: " + flightId);
        }
    }

    @Override
    public void rejectFlight(Long flightId) {
        Optional<Flight> flight = flightRepository.findById(flightId);
        if (flight.isPresent()) {
            Flight existingFlight = flight.get();
            existingFlight.setStatus("Rejected");
            flightRepository.save(existingFlight);
        } else {
            throw new RuntimeException("Flight not found with ID: " + flightId);
        }
    }
}
