import rooms.*;
import inventory.*;
import service.*;
import model.*;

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
    }
}