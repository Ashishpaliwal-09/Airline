package com.shree.airlines.service;

import com.shree.airlines.entity.Booking;

import java.util.List;
import java.util.Optional;

public interface BookingService {
    Booking saveBooking(Booking booking);
    Optional<Booking> getBookingById(Long bookingId);
    List<Booking> getAllBookings();
    void deleteBooking(Long bookingId);
}
