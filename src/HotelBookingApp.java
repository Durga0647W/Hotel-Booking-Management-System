import rooms.*;
import rooms.*;
import inventory.*;
import service.*;
import model.*;
import addon.*;

import java.util.*;

public class HotelBookingApp {

    public static void main(String[] args) {

        // UC-1
        System.out.println("===== Hotel Booking System v1.0 =====");

        // UC-2
        Room single = new SingleRoom();
        Room doubleRoom = new DoubleRoom();
        Room suite = new SuiteRoom();

        List<Room> rooms = new ArrayList<>();
        rooms.add(single);
        rooms.add(doubleRoom);
        rooms.add(suite);

        // UC-3
        RoomInventory inventory = new RoomInventory();

        // UC-4
        SearchService searchService = new SearchService(inventory);
        searchService.searchAvailableRooms(rooms);

        // UC-5
        BookingRequestQueue bookingQueue = new BookingRequestQueue();
        bookingQueue.addRequest(new Reservation("Alice","Single Room"));
        bookingQueue.addRequest(new Reservation("Bob","Double Room"));

        Queue<Reservation> queue = bookingQueue.getQueue();

        // UC-6
        BookingService bookingService = new BookingService(inventory);
        bookingService.processBookingQueue(queue);

        // UC-7 (Add-On Services)

        System.out.println("\n===== Add-On Services =====");

        AddOnServiceManager serviceManager = new AddOnServiceManager();

        // ⚠️ Example reservation IDs (since UC-6 currently prints IDs but doesn't return them)
        String reservation1 = "SI101";
        String reservation2 = "DO202";

        AddOnService breakfast = new AddOnService("Breakfast", 15);
        AddOnService wifi = new AddOnService("WiFi", 10);
        AddOnService pickup = new AddOnService("Airport Pickup", 25);

        // Add services to reservations
        serviceManager.addService(reservation1, breakfast);
        serviceManager.addService(reservation1, wifi);

        serviceManager.addService(reservation2, pickup);

        // Display services
        serviceManager.displayServices(reservation1);
        System.out.println("Total Cost: $" + serviceManager.calculateTotalCost(reservation1));

        serviceManager.displayServices(reservation2);
        System.out.println("Total Cost: $" + serviceManager.calculateTotalCost(reservation2));
    }
}