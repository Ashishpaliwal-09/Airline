package com.shree.airlines.entity;

import java.io.Serializable;

import javax.persistence.*;

@Entity
public class CharterRequest implements Serializable  {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int charterID;

    private String requestorDetails;
    
    private int numberOfPassengers;
    
    private String destination;
    
    private String dates;
    
    private String status; // Approved, Rejected, Pendings
    
    @ManyToOne
    @JoinColumn(name = "admin_id") 
    private Admin admin;
    
	public int getCharterID() {
		return charterID;
	}
	public void setCharterID(int charterID) {
		this.charterID = charterID;
	}
	public String getRequestorDetails() {
		return requestorDetails;
	}
	public void setRequestorDetails(String requestorDetails) {
		this.requestorDetails = requestorDetails;
	}
	public int getNumberOfPassengers() {
		return numberOfPassengers;
	}
	public void setNumberOfPassengers(int numberOfPassengers) {
		this.numberOfPassengers = numberOfPassengers;
	}
	public String getDestination() {
		return destination;
	}
	public void setDestination(String destination) {
		this.destination = destination;
	}
	public String getDates() {
		return dates;
	}
	public void setDates(String dates) {
		this.dates = dates;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	@Override
	public String toString() {
		return "CharterRequest [charterID=" + charterID + ", requestorDetails=" + requestorDetails
				+ ", numberOfPassengers=" + numberOfPassengers + ", destination=" + destination + ", dates=" + dates
				+ ", status=" + status + "]";
	}
    
    
}
