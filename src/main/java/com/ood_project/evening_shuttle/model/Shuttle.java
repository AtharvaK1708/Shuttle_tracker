package com.ood_project.evening_shuttle.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.util.ArrayList;
import java.util.List;

// Get access to Shuttle collection in the MongoDB database

@Document(collection = "Shuttle")
public class Shuttle {

    @Id
    private String id;

    // Initial latitude and longitude for the shuttle (College place)
    public static final double CAMPUS_LATITUDE = 43.03;
    public static final double CAMPUS_LONGITUDE = -76.13;

    private double latitude;
    private double longitude;
    private List<String> passengerAddresses;
    private String status;

    // Initial state of the shuttle

    public Shuttle() {
        this.latitude = CAMPUS_LATITUDE;
        this.longitude = CAMPUS_LONGITUDE;
        this.passengerAddresses = new ArrayList<>();
        this.status = "waiting";
    }

    // Getters and Setters

    public double getLatitude() {
        return latitude;
    }

    public void setLatitude(double latitude) {
        this.latitude = latitude;
    }

    public double getLongitude() {
        return longitude;
    }

    public void setLongitude(double longitude) {
        this.longitude = longitude;
    }

    public List<String> getPassengerAddresses() {
        return passengerAddresses;
    }

    public void setPassengerAddresses(List<String> passengerAddresses) {
        this.passengerAddresses = passengerAddresses;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void addPassenger(String address) {
        passengerAddresses.add(address);
    }

    // Used to check if the shuttle has passengers and can leave the campus stop
    public boolean hasPassengers() {
        return !passengerAddresses.isEmpty();
    }
}