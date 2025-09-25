package main_ridejava;

class RideLinkedList {
    private Node head;
    
    // Insert at end
    public Node getHead() {
        return head;
    }

    public void insertAtEnd(RideRequest ride) {
        Node newNode = new Node(ride);
        if (head == null) {
            head = newNode;
        } else {
            Node current = head;
            while (current.next != null) {
                current = current.next;
            }
            current.next = newNode;
        }
    }

    // Delete by rideId
    public void deleteById(int rideId) {
        Node current = head;
        Node prev = null;

        while (current != null) {
            if (current.rideRequest.getRideId() == rideId) {
                if (prev != null) {
                    prev.next = current.next;
                } else {
                    head = current.next;
                }
                System.out.println("🗑️ Ride " + rideId + " deleted.");
                return;
            }
            prev = current;
            current = current.next;
        }
        System.out.println("❌ Ride " + rideId + " not found.");
    }

    // Search by rideId
    public RideRequest searchById(int rideId) {
        Node current = head;
        while (current != null) {
            if (current.rideRequest.getRideId() == rideId) {
                return current.rideRequest;
            }
            current = current.next;
        }
        return null;
    }

    // Display all rides in a nice table
    public void displayAll() {
        if (head == null) {
            System.out.println("❌ No rides available.");
            return;
        }

        System.out.println("\n================= 📋 Ride List =================");
        System.out.printf("%-5s %-15s %-15s %-15s %-10s\n", 
                          "ID", "Passenger", "Pickup", "Dropoff", "Fare(R)");
        System.out.println("-----------------------------------------------------------");

        Node current = head;
        while (current != null) {
            RideRequest r = current.rideRequest;
            System.out.printf("%-5d %-15s %-15s %-15s R%-10.2f\n", 
                              r.getRideId(), 
                              r.getPassengerName(), 
                              r.getPickupLocation(), 
                              r.getDropoffLocation(), 
                              r.getFare());
            current = current.next;
        }
        System.out.println("===========================================================\n");
    }
}
