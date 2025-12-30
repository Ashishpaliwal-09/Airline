package com.shree.airlines.entity;


import javax.persistence.*;

import java.io.Serializable;
import java.time.LocalDateTime;

@Entity
@Table(name = "web_checkin")
public class WebCheckIn implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long checkInId; // Unique ID for each check-in event

    @ManyToOne
    @JoinColumn(name = "passenger_id", nullable = false) // Link to the user who is checking in
    private User user;
    

    @ManyToOne
    @JoinColumn(name = "flight_id", nullable = false) // Link to the flight being checked into
    private Flight flight;
    

    @Column(name = "checkin_status", nullable = false)
    private String checkInStatus; // Status of the check-in (e.g., "Checked-In", "Pending")

    @Column(name = "checkin_time", nullable = false)
    private LocalDateTime checkInTime; // Time when check-in happened

    @ManyToOne
    @JoinColumn(name = "baggage_id") // Optional: Link to the baggage associated with the check-in
    private Baggage baggage;

    @Column(name = "additional_fee")
    private Double additionalFee; // Optional: Additional fee for excess baggage

    // Constructors
    public WebCheckIn() {}

    public WebCheckIn(User user, Flight flight, String checkInStatus, LocalDateTime checkInTime, Baggage baggage, Double additionalFee) {
        this.user = user;
        this.flight = flight;
        this.checkInStatus = checkInStatus;
        this.checkInTime = checkInTime;
        this.baggage = baggage;
        this.additionalFee = additionalFee;
    }

    // Getters and Setters
    public Long getCheckInId() {
        return checkInId;
    }

    public void setCheckInId(Long checkInId) {
        this.checkInId = checkInId;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Flight getFlight() {
        return flight;
    }

    public void setFlight(Flight flight) {
        this.flight = flight;
    }

    public String getCheckInStatus() {
        return checkInStatus;
    }

    public void setCheckInStatus(String checkInStatus) {
        this.checkInStatus = checkInStatus;
    }

    public LocalDateTime getCheckInTime() {
        return checkInTime;
    }

    public void setCheckInTime(LocalDateTime checkInTime) {
        this.checkInTime = checkInTime;
    }

    public Baggage getBaggage() {
        return baggage;
    }

    public void setBaggage(Baggage baggage) {
        this.baggage = baggage;
    }

    public Double getAdditionalFee() {
        return additionalFee;
    }

    public void setAdditionalFee(Double additionalFee) {
        this.additionalFee = additionalFee;
    }

    @Override
    public String toString() {
        return "WebCheckIn{" +
                "checkInId=" + checkInId +
                ", user=" + user.getUserId() +
                ", flight=" + flight.getFlightId() +
                ", checkInStatus='" + checkInStatus + '\'' +
                ", checkInTime=" + checkInTime +
                ", baggage=" + (baggage != null ? baggage.getBaggageId() : "None") +
                ", additionalFee=" + additionalFee +
                '}';
    }
}
