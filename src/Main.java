import Taxi_Booking_System.BookingSystem;

import java.util.Scanner;


public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        BookingSystem system = new BookingSystem(4); // Initialize system with 4 taxis

        System.out.println("⚡ Welcome to the Automated Taxi Booking System ⚡");

        while (true) {
            System.out.println("\n1. Book a Ride");
            System.out.println("2. View Taxi Statistics & History");
            System.out.println("3. Exit Application");
            System.out.print("Enter your choice: ");

            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter Customer ID (Integer): ");
                    int customerId = scanner.nextInt();
                    System.out.print("Enter Pickup Point (A-F): ");
                    char pickup = scanner.next().toUpperCase().charAt(0);
                    System.out.print("Enter Drop Point (A-F): ");
                    char drop = scanner.next().toUpperCase().charAt(0);
                    System.out.print("Enter Pickup Time (0-23 Hours): ");
                    int pickupTime = scanner.nextInt();

                    system.bookTaxi(customerId, pickup, drop, pickupTime);
                    break;

                case 2:
                    system.displayTaxiDetails();
                    break;

                case 3:
                    System.out.println("Thank you for using our booking application! Goodbye.");
                    scanner.close();
                    System.exit(0);

                default:
                    System.out.println("⚠️ Invalid choice. Please pick an option from the menu.");
            }
        }
    }
}