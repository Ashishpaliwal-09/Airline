package com.shree.airlines.entity;

import java.io.Serializable;
import java.time.LocalDateTime;
import javax.persistence.*;

@Entity
@Table(name = "boarding_passes")
public class BoardingPass implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long boardingPassID; 

    @ManyToOne
    @JoinColumn(name = "passenger_id", nullable = false)
    private User passenger; // Reference to the passenger

    @ManyToOne
    @JoinColumn(name = "flight_id", nullable = false)
    private Flight flight; // Reference to the flight

    private String seatNumber; // Seat assigned to the passenger
    private LocalDateTime boardingTime; // Time when boarding begins
    private String departureGate; // Departure gate information
    private String qrCode; 

    @Column(nullable = false)
    private String status; // Status of the boarding pass ("Checked In", "Not Checked In")

   
    
    
    
    
    public BoardingPass() {}

    // Parameterized constructor
    public BoardingPass(User passenger, Flight flight, String seatNumber, LocalDateTime boardingTime, String departureGate, String qrCode, String status) {
        this.passenger = passenger;
        this.flight = flight;
        this.seatNumber = seatNumber;
        this.boardingTime = boardingTime;
        this.departureGate = departureGate;
        this.qrCode = qrCode;
        this.status = status;
    }

    // Getters and Setters
    public Long getBoardingPassID() {
        return boardingPassID;
    }

    public void setBoardingPassID(Long boardingPassID) {
        this.boardingPassID = boardingPassID;
    }

    public User getPassenger() {
        return passenger;
    }

    public void setPassenger(User passenger) {
        this.passenger = passenger;
    }

    public Flight getFlight() {
        return flight;
    }

    public void setFlight(Flight flight) {
        this.flight = flight;
    }

    public String getSeatNumber() {
        return seatNumber;
    }

    public void setSeatNumber(String seatNumber) {
        this.seatNumber = seatNumber;
    }

    public LocalDateTime getBoardingTime() {
        return boardingTime;
    }

    public void setBoardingTime(LocalDateTime boardingTime) {
        this.boardingTime = boardingTime;
    }

    public String getDepartureGate() {
        return departureGate;
    }

    public void setDepartureGate(String departureGate) {
        this.departureGate = departureGate;
    }

    public String getQrCode() {
        return qrCode;
    }

    public void setQrCode(String qrCode) {
        this.qrCode = qrCode;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "BoardingPass{" +
                "boardingPassID=" + boardingPassID +
                ", passenger=" + passenger.getUserId() + // Assuming getUserId() exists in User class
                ", flight=" + flight.getFlightId() + // Assuming getFlightId() exists in Flight class
                ", seatNumber='" + seatNumber + '\'' +
                ", boardingTime=" + boardingTime +
                ", departureGate='" + departureGate + '\'' +
                ", qrCode='" + qrCode + '\'' +
                ", status='" + status + '\'' +
                '}';
    }
}
