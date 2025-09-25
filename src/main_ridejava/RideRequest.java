/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package main_ridejava;

/**
 *
 * @author TSHEDZA
 */
public class RideRequest {
    // Encapsulated attributes
    private int rideId;
    private String passengerName;
    private String pickupLocation;
    private String dropoffLocation;
    private double fare;

    // Parameterized constructor
    public RideRequest(int rideId, String passengerName, String pickupLocation, String dropoffLocation, double fare) {
        this.rideId = rideId;
        this.passengerName = passengerName;
        this.pickupLocation = pickupLocation;
        this.dropoffLocation = dropoffLocation;
        this.fare = fare;
    }

    // Getters
    public int getRideId() {
        return rideId;
    }

    public String getPassengerName() {
        return passengerName;
    }

    public String getPickupLocation() {
        return pickupLocation;
    }

    public String getDropoffLocation() {
        return dropoffLocation;
    }

    public double getFare() {
        return fare;
    }

    // Setters
    public void setPassengerName(String passengerName) {
        this.passengerName = passengerName;
    }

    public void setPickupLocation(String pickupLocation) {
        this.pickupLocation = pickupLocation;
    }

    public void setDropoffLocation(String dropoffLocation) {
        this.dropoffLocation = dropoffLocation;
    }

    public void setFare(double fare) {
        this.fare = fare;
    }

    // Display ride details
   public void display() {
    System.out.println("\n================= 📋 Ride Details =================");
    System.out.printf("%-5s %-15s %-15s %-15s %-10s\n", "ID", "Passenger", "Pickup", "Dropoff", "Fare(R)");
    System.out.println("-----------------------------------------------------------");
    System.out.printf("%-5d %-15s %-15s %-15s R%-10.2f\n", 
                      rideId, passengerName, pickupLocation, dropoffLocation, fare);
    System.out.println("===========================================================\n");
 }

}

