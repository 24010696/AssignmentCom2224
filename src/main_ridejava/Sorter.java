package main_ridejava;

public class Sorter {

    // Convert linked list into array
    public static RideRequest[] convertListToArray(RideLinkedList list) {
        Node current = list.getHead();
        int count = 0;
        while (current != null) {
            count++;
            current = current.next;
        }

        RideRequest[] arr = new RideRequest[count];
        current = list.getHead();
        int i = 0;
        while (current != null) {
            arr[i++] = current.rideRequest;
            current = current.next;
        }
        return arr;
    }

    // Insertion sort by fare
    public static void insertionSortByFare(RideRequest[] arr) {
        for (int i = 1; i < arr.length; i++) {
            RideRequest key = arr[i];
            int j = i - 1;
            while (j >= 0 && arr[j].getFare() > key.getFare()) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = key;
        }
    }

    // Display rides sorted by fare in table format
    public static void displaySortedByFare(RideLinkedList list) {
        RideRequest[] arr = convertListToArray(list);
        insertionSortByFare(arr);

        if (arr.length == 0) {
            System.out.println("❌ No rides available.");
            return;
        }

        System.out.println("\n================= 📊 Rides Sorted by Fare =================");
        System.out.printf("%-5s %-15s %-15s %-15s %-10s\n", "ID", "Passenger", "Pickup", "Dropoff", "Fare(R)");
        System.out.println("-----------------------------------------------------------");

        for (RideRequest ride : arr) {
            System.out.printf("%-5d %-15s %-15s %-15s R%-10.2f\n",
                              ride.getRideId(),
                              ride.getPassengerName(),
                              ride.getPickupLocation(),
                              ride.getDropoffLocation(),
                              ride.getFare());
        }
        System.out.println("===========================================================\n");
    }
}
