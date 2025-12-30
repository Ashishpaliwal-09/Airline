package com.shree.airlines.entity;

import javax.persistence.*;

import java.io.Serializable;
import java.util.Date;

@Entity
@Table(name = "luggage_check")
public class LuggageCheck  implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long luggageCheckId; // Unique ID for each luggage check

    @ManyToOne
    @JoinColumn(name = "passenger_id", nullable = false) 
    private User passenger;

    @ManyToOne
    @JoinColumn(name = "booking_id", nullable = false) 
    private Booking booking; 

    private double weight; 
    @Column(name = "status", nullable = false)
    private String status; // Status of the luggage check ("Checked-In", "In-Transit", "Claimed")

    @Temporal(TemporalType.TIMESTAMP)
    private Date checkInTime; // Timestamp of when the luggage was checked in

    private double additionalFee; // Additional fee for excess luggage

    // Constructors
    public LuggageCheck() {}

    public LuggageCheck(User passenger, Booking booking, double weight, String status, double additionalFee) {
        this.passenger = passenger;
        this.booking = booking;
        this.weight = weight;
        this.status = status;
        this.checkInTime = new Date(); // Automatically set check-in time
        this.additionalFee = additionalFee;
    }

    // Getters and Setters
    public Long getLuggageCheckId() {
        return luggageCheckId;
    }

    public void setLuggageCheckId(Long luggageCheckId) {
        this.luggageCheckId = luggageCheckId;
    }

    public User getPassenger() {
        return passenger;
    }

    public void setPassenger(User passenger) {
        this.passenger = passenger;
    }

    public Booking getBooking() {
        return booking;
    }

    public void setBooking(Booking booking) {
        this.booking = booking;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Date getCheckInTime() {
        return checkInTime;
    }

    public void setCheckInTime(Date checkInTime) {
        this.checkInTime = checkInTime;
    }

    public double getAdditionalFee() {
        return additionalFee;
    }

    public void setAdditionalFee(double additionalFee) {
        this.additionalFee = additionalFee;
    }

    @Override
    public String toString() {
        return "LuggageCheck{" +
                "luggageCheckId=" + luggageCheckId +
                ", passenger=" + passenger.getUserId() + // Assuming getUserId() exists in User class
                ", booking=" + booking.getBookingId() + // Assuming getBookingId() exists in Booking class
                ", weight=" + weight +
                ", status='" + status + '\'' +
                ", checkInTime=" + checkInTime +
                ", additionalFee=" + additionalFee +
                '}';
    }
}
