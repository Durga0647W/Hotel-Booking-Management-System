import rooms.*;
import inventory.*;
import service.*;
import model.*;
import addon.*;
import history.*;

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

        // UC-6 + UC-8 (history integration)
        BookingHistory history = new BookingHistory();
        BookingService bookingService = new BookingService(inventory, history);
        bookingService.processBookingQueue(queue);

        // UC-7 (Add-ons)
        System.out.println("\n===== Add-On Services =====");

        AddOnServiceManager serviceManager = new AddOnServiceManager();

        String res1 = "SI101";

        serviceManager.addService(res1, new AddOnService("Breakfast", 15));
        serviceManager.addService(res1, new AddOnService("WiFi", 10));

        serviceManager.displayServices(res1);
        System.out.println("Total Cost: $" + serviceManager.calculateTotalCost(res1));

        // UC-8 Display History
        history.displayHistory();

        // UC-8 Reporting
        BookingReportService reportService = new BookingReportService();
        reportService.generateSummary(history.getBookings());
    }
}