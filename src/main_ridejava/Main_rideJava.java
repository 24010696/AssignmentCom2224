package main_ridejava;

import java.util.Scanner;
import java.util.Random;

public class Main_rideJava {
    // ANSI color codes
    public static final String RESET = "\u001B[0m";
    public static final String RED = "\u001B[31m";
    public static final String GREEN = "\u001B[32m";
    public static final String YELLOW = "\u001B[33m";
    public static final String BLUE = "\u001B[34m";
    public static final String CYAN = "\u001B[36m";
    public static final String PURPLE = "\u001B[35m";

    // Spinner animation
    public static void showLoading(String message, int durationMillis) {
        String[] spinner = {"|", "/", "-", "\\"};
        int cycles = durationMillis / 100;
        System.out.print(message + " ");
        for (int i = 0; i < cycles; i++) {
            System.out.print("\b" + spinner[i % spinner.length]);
            try { Thread.sleep(100); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
        }
        System.out.print("\b");
        System.out.println(GREEN + "✅ Done!" + RESET);
    }

    public static void main(String[] args) {
        Scanner ride_with_us = new Scanner(System.in);
        RideLinkedList rideList = new RideLinkedList();
        Random rand = new Random();

        // Welcome banner
        System.out.println(BLUE + "===========================================");
        System.out.println("🚗  WELCOME TO RIDE SHARING BOOKING MANAGER  🚗");
        System.out.println("===========================================" + RESET);

        // Auto ID counter
        int idCounter = 1;

        // Preload some rides
        String[] names = {"Masangu", "Takalani", "Nthabiseng", "Karabo", "Ayanda", "Kgomotso"};
        String[] pickups = {"Thohoyandou", "Tzaneen", "Polokwane", "Louis Trichardt", "Makhado", "Giyani"};
        String[] dropoffs = {"Polokwane", "Makhado", "Thohoyandou", "Tzaneen", "Johannesburg", "Pretoria"};

        for (int i = 0; i < 5; i++) {
            rideList.insertAtEnd(new RideRequest(
                    idCounter++,
                    names[rand.nextInt(names.length)],
                    pickups[rand.nextInt(pickups.length)],
                    dropoffs[rand.nextInt(dropoffs.length)],
                    50 + rand.nextInt(400)
            ));
        }

        System.out.println(GREEN + "\n✨ Suggested rides have been loaded!" + RESET);
        rideList.displayAll();

        String[] menuOptions = {
                "Add Ride Request (Auto ID)",
                "Delete Ride by ID",
                "Search Ride by ID",
                "Display All Rides",
                "Sort Rides by Fare",
                "Print Rides in Reverse",
                "Calculate Total Fare",
                "Exit\n"
        };

        String[] exitQuotes = {
                "Keep moving forward 🚀",
                "Thanks for riding with us. Stay awesome! ✨",
                "Life is a journey, enjoy the ride 🛣️",
                "Goodbye! Don’t forget to tip your driver 😉",
                "Adventure awaits... until next time 🌍"
        };

        int choice;
        do {
            // Fancy menu with dashes
           System.out.println(PURPLE + "\n---------------------------------------------" + RESET);
           System.out.println(PURPLE + "|           🚦 RIDE SHARING MENU 🚦           |" + RESET);
           System.out.println(PURPLE + "---------------------------------------------" + RESET);

           for (int i = 0; i < menuOptions.length; i++) {
              System.out.printf("| %d. %-35s |\n", i + 1, menuOptions[i]);
                 }

            System.out.println(PURPLE + "---------------------------------------------" + RESET);


            System.out.print(CYAN + "\n👉 Enter your choice: " + RESET);
            choice = ride_with_us.nextInt();

            switch (choice) {
                case 1: // Add Ride Request (Auto ID)
                       System.out.println(YELLOW + "\n✨ Let's add a new ride!" + RESET);
                         int rideId = idCounter++; // auto-generate ID
                     ride_with_us.nextLine(); // consume newline

                      System.out.print("Passenger Name: ");
                      String name = ride_with_us.nextLine();

                      System.out.print("Pickup Location: ");
                      String pickup = ride_with_us.nextLine();

                      System.out.print("Dropoff Location: ");
                      String dropoff = ride_with_us.nextLine();

                         // Simulate distance (5 - 55 km)
                     Random randDistance = new Random();
                     int distanceKm = 5 + randDistance.nextInt(51); // random distance 5-55 km

                     // Fare calculation
                     double baseFare = 20.0;    // minimum fare
                    double ratePerKm = 5.0;    // R5 per km
                    double fare = baseFare + (distanceKm * ratePerKm);

                     System.out.println(CYAN + "\nDistance: " + distanceKm + " km" + RESET);
                    System.out.println(GREEN + "Calculated fare: R" + fare + RESET);

                     // Confirm booking
                    System.out.print("Do you want to book this ride? (yes=1 / no=0): ");
                     int confirm = ride_with_us.nextInt();

                    if (confirm == 1) {
                       rideList.insertAtEnd(new RideRequest(rideId, name, pickup, dropoff, fare));
                       showLoading("Adding your ride...", 1200);
                       
                             // Mini receipt
                        System.out.println(PURPLE + "\n📄 Your Ride Receipt" + RESET);
                        System.out.println(PURPLE + "------------------------------------------" + RESET);
                         System.out.printf("%-8s %-15s %-12s %-12s %-8s\n", 
                          "Ride ID", "Passenger", "Pickup", "Dropoff", "Fare");
                         System.out.println(PURPLE + "------------------------------------------" + RESET);
                         System.out.printf("%-8d %-15s %-12s %-12s R%-7.2f\n", 
                          rideId, name, pickup, dropoff, fare);
                         System.out.println(PURPLE + "------------------------------------------\n" + RESET);
                         
                       System.out.println(GREEN + "✅ Ride booked successfully! (Auto-ID: " + rideId + ")" + RESET);
                    } else {
                        System.out.println(RED + "Booking cancelled." + RESET);
                        }
                       break;


                case 2: // Delete Ride
                    System.out.print(YELLOW + "\nEnter Ride ID to delete: " + RESET);
                    int deleteId = ride_with_us.nextInt();
                    showLoading("Removing ride...", 1000);
                    rideList.deleteById(deleteId);
                    break;

                case 3: // Search Ride
                    System.out.print(YELLOW + "\nEnter Ride ID to search: " + RESET);
                    int searchId = ride_with_us.nextInt();
                    showLoading("Searching for your ride...", 1200);
                    RideRequest found = rideList.searchById(searchId);
                    if (found != null) {
                        System.out.println(GREEN + "🎉 Ride found:" + RESET);
                        found.display();
                    } else {
                        System.out.println(RED + "❌ Ride not found." + RESET);
                    }
                    break;

                case 4: // Display All
                    System.out.println("\n📋 All rides:");
                    rideList.displayAll();
                    break;

                case 5: // Sort by fare
                    Sorter.displaySortedByFare(rideList);
                    break;

                case 6: // Reverse
                    RideRequest[] arr = Sorter.convertListToArray(rideList);
                    ReverseOrder.displayRides(arr, arr.length - 1);
                    break;

                case 7: // Total fare
                    RideRequest[] arr2 = Sorter.convertListToArray(rideList);
                    double totalFare = RideCalculator.calculateTotalFare(arr2, arr2.length - 1);
                    System.out.println(GREEN + "💰 Total fare: R" + totalFare + RESET);
                    break;

                case 8: // Exit
                    System.out.println("\n🚪 Exiting program...");
                    System.out.println(BLUE + exitQuotes[rand.nextInt(exitQuotes.length)] + RESET);
                    break;

                default:
                    System.out.println(RED + "⚠️ Invalid choice. Please try again." + RESET);
            }

        } while (choice != 8);

        ride_with_us.close();
    }
}
