package Taxi_Booking_System;

import org.w3c.dom.stylesheets.LinkStyle;

import java.util.ArrayList;
import java.util.List;

public class Taxi {
    private int id;
    private char currentLocation;
    private int totalEarnings;
    private int freeTime;
    private List<String> tripHistory;

    public Taxi (int id) {
        this.id = id;
        this.currentLocation = 'A';
        this.totalEarnings = 0;
        this.freeTime = 6;
        this.tripHistory = new ArrayList<>();
    }

    public int getId () {
        return id;
    }
    public char getCurrentLocation () {
        return currentLocation;
    }
    public void setCurrentLocation (char currentLocation) {
        this.currentLocation = currentLocation;
    }
    public int getTotalEarnings() { return totalEarnings; }
    public void addEarnings (int earnings) {
        this.totalEarnings = earnings;
    }
    public int getFreeTime() { return freeTime; }
    public void setFreeTime(int freeTime) { this.freeTime = freeTime; }
    public List<String> getTripHistory() { return tripHistory; }

    public void addTripLog(String log) {
        this.tripHistory.add(log);
    }

}
