import rooms.*;
import inventory.RoomInventory;

/**
 * Hotel Booking Management System
 *
 * Demonstrates centralized room inventory using HashMap.
 */

public class HotelBookingApp {

    public static void main(String[] args) {

        System.out.println("===== Hotel Booking System v1.0 =====");

        // Create room objects (domain model)
        Room single = new SingleRoom();
        Room doubleRoom = new DoubleRoom();
        Room suite = new SuiteRoom();

        // Initialize inventory system
        RoomInventory inventory = new RoomInventory();

        System.out.println("\n--- Room Details ---");

        single.displayRoomDetails();
        System.out.println("Available: " + inventory.getAvailability("Single Room"));

        doubleRoom.displayRoomDetails();
        System.out.println("Available: " + inventory.getAvailability("Double Room"));

        suite.displayRoomDetails();
        System.out.println("Available: " + inventory.getAvailability("Suite Room"));

        // Display centralized inventory
        inventory.displayInventory();
    }
}