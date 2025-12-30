package com.shree.airlines.entity;

import java.io.Serializable;
import java.util.List;

import javax.persistence.*;

import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Table(name = "baggage")
public class Baggage implements Serializable {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long baggageId; // Unique ID for each baggage
    
    private double weight; 

    @Column(name = "status")
    private String status; // Status of the baggage (e.g., "Checked-In", "In-Transit", "Arrived")
    
    @Column(name="additionalFee")
    private Double additionalFee; // Additional fee for excess baggage
    
    @ManyToOne
    @JoinColumn(name = "flight_id")
    private Flight flight;
    
    @ManyToOne
    @JoinColumn(name = "passenger_id") // Foreign key to link to the passenger
    @JsonIgnore
    private User passenger; // The user (passenger) who checked in the baggage

    @OneToMany(mappedBy = "baggage")
    private List<WebCheckIn> webCheckIns;
 
    

    // Constructors
    public Baggage() {}

    public Baggage(double weight, User passenger, String status, Double additionalFee) {
        this.weight = weight;
        this.passenger = passenger;
        this.status = status;
        this.additionalFee = additionalFee;
    }

    // Getters and Setters
    public Long getBaggageId() {
        return baggageId;
    }

    public void setBaggageId(Long baggageId) {
        this.baggageId = baggageId;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public User getPassenger() {
        return passenger;
    }

    public void setPassenger(User passenger) {
        this.passenger = passenger;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Double getAdditionalFee() {
        return additionalFee;
    }

    public void setAdditionalFee(Double additionalFee) {
        this.additionalFee = additionalFee;
    }

    @Override
    public String toString() {
        return "Baggage{" +
                "baggageId=" + baggageId +
                ", weight=" + weight +
                ", passenger=" + passenger.getUserId() + // Assuming getUserId() exists in User class
                ", status='" + status + '\'' +
                ", additionalFee=" + additionalFee +
                '}';
    }
}
