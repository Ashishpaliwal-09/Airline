package com.shree.airlines.entity;


import java.io.Serializable;

import javax.persistence.*;

@Entity
@Table(name = "seats")
public class Seat implements Serializable  {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long seatId;

    @Column(nullable = false)
    private String seatNumber;

    @Column(nullable = false)
    private boolean isAvailable;

    @Column(nullable = false)
    private String seatClass; // Economy, Business, etc.

    @Column(nullable = false)
    private double seatPrice;

    @Column(nullable = false)
    private boolean isPaidSeat; // True for paid seats, false for free

    @ManyToOne
    @JoinColumn(name = "flight_id", nullable = false)
    private Flight flight;

    @ManyToOne
    @JoinColumn(name = "booking_id", nullable = true)
    private Booking booking;

    public Seat() {}

    public Seat(String seatNumber, boolean isAvailable, String seatClass, double seatPrice, boolean isPaidSeat, Flight flight) {
        this.seatNumber = seatNumber;
        this.isAvailable = isAvailable;
        this.seatClass = seatClass;
        this.seatPrice = seatPrice;
        this.isPaidSeat = isPaidSeat;
        this.flight = flight;
    }

    // Getters and Setters

    public Long getSeatId() {
        return seatId;
    }

    public void setSeatId(Long seatId) {
        this.seatId = seatId;
    }

    public String getSeatNumber() {
        return seatNumber;
    }

    public void setSeatNumber(String seatNumber) {
        this.seatNumber = seatNumber;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void setAvailable(boolean available) {
        isAvailable = available;
    }

    public String getSeatClass() {
        return seatClass;
    }

    public void setSeatClass(String seatClass) {
        this.seatClass = seatClass;
    }

    public double getSeatPrice() {
        return seatPrice;
    }

    public void setSeatPrice(double seatPrice) {
        this.seatPrice = seatPrice;
    }

    public boolean isPaidSeat() {
        return isPaidSeat;
    }

    public void setPaidSeat(boolean paidSeat) {
        isPaidSeat = paidSeat;
    }

    public Flight getFlight() {
        return flight;
    }

    public void setFlight(Flight flight) {
        this.flight = flight;
    }

    public Booking getBooking() {
        return booking;
    }

    public void setBooking(Booking booking) {
        this.booking = booking;
    }

	public void setCost(double seatCost) {
		// TODO Auto-generated method stub
		
	}

	
}
