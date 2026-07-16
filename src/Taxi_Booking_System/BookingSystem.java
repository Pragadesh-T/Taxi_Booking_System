package Taxi_Booking_System;

import java.util.ArrayList;
import java.util.List;

public class BookingSystem {
    private List<Taxi> taxis;
    private int bookingIdCounter;

    public BookingSystem(int numberOfTaxis) {
        taxis = new ArrayList<>();
        bookingIdCounter = 1;
        for (int i = 1; i <= numberOfTaxis; i++) {
            taxis.add(new Taxi(i));
        }
    }
    // 1 A D 10
//    Allocated Taxi ID : 1
//    Booking ID        : 1
//    Total Fare        : Rs. 500

    public void bookTaxi(int customerId, char pickup, char drop, int pickupTime) {
        // Validate inputs
        if (pickup < 'A' || pickup > 'F' || drop < 'A' || drop > 'F' || pickup == drop) {
            System.out.println("❌ Invalid pickup or drop location. Choose between A and F.");
            return;
        }


        Taxi selectedTaxi = null;
        int minDistance = Integer.MAX_VALUE;

        for (Taxi taxi : taxis) {

            if (taxi.getFreeTime() <= pickupTime) {

                int distance = Math.abs(taxi.getCurrentLocation() - pickup);

                if (distance == 0) {

                    if (selectedTaxi == null) {
                        selectedTaxi = taxi;
                        minDistance = 0;
                    }
                    // Same pickup point-la 2 taxis irundha
                    else if (minDistance == 0 &&
                            taxi.getTotalEarnings() < selectedTaxi.getTotalEarnings()) {

                        selectedTaxi = taxi;
                    }
                }

                else if (distance < minDistance) {

                    minDistance = distance;
                    selectedTaxi = taxi;
                }


                else if (distance == minDistance &&
                        taxi.getTotalEarnings() < selectedTaxi.getTotalEarnings()) {

                    selectedTaxi = taxi;
                }
            }
        }

        // If no taxi is free, reject booking
        if (selectedTaxi == null) {

            System.out.println("❌ Booking Rejected: No taxis available at this time.");
            return;
        }

        // Calculate Distance, Fare, and Time
        int distanceBetweenPoints = Math.abs(pickup - drop) * 15; // 15 KM between each point
        int fare = ((distanceBetweenPoints - 5) * 10) + 100;      // Rs. 100 for first 5KM, Rs. 10/KM after
        int travelTime = Math.abs(pickup - drop);                // 1 hour per point distance

        // Update Taxi State
        selectedTaxi.setCurrentLocation(drop);
        selectedTaxi.setFreeTime(pickupTime + travelTime);
        selectedTaxi.addEarnings(fare);

        // Log history data
        String log = String.format("BookingID: %d | CustomerID: %d | From: %c | To: %c | PickupTime: %d | DropTime: %d | Fare: Rs.%d",
                bookingIdCounter, customerId, pickup, drop, pickupTime, (pickupTime + travelTime), fare);
        selectedTaxi.addTripLog(log);

        // Display confirmation
        System.out.println("=========================================");
        System.out.println("🚕 TAXI BOOKED SUCCESSFULLY!");
        System.out.println("=========================================");
        System.out.println("Allocated Taxi ID : " + selectedTaxi.getId());
        System.out.println("Booking ID        : " + bookingIdCounter);
        System.out.println("Total Fare        : Rs. " + fare);
        System.out.println("=========================================");

        bookingIdCounter++;
    }

    public void displayTaxiDetails() {
        System.out.println("\n=========================================");
        System.out.println("       🚖 TAXI EARNINGS & HISTORY 🚖      ");
        System.out.println("=========================================");
        for (Taxi taxi : taxis) {
            System.out.println("Taxi-" + taxi.getId() + " | Total Earnings: Rs. " + taxi.getTotalEarnings() + " | Next Available Time: " + taxi.getFreeTime() + " Hours");
            if (taxi.getTripHistory().isEmpty()) {
                System.out.println("   No trips completed yet.");
            } else {
                for (String log : taxi.getTripHistory()) {
                    System.out.println("   -> " + log);
                }
            }
            System.out.println("-----------------------------------------");
        }
    }
}