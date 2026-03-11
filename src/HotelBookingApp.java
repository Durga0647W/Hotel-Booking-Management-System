import rooms.*;
import inventory.RoomInventory;
import service.SearchService;
import java.util.ArrayList;
import java.util.List;

public class HotelBookingApp {
    public static void main(String[] args) {
        System.out.println("===== Hotel Booking System v1.0 =====");
        // Create room objects
        Room single = new SingleRoom();
        Room doubleRoom = new DoubleRoom();
        Room suite = new SuiteRoom();
        // Store rooms in a list
        List<Room> rooms = new ArrayList<>();
        rooms.add(new SingleRoom());
        rooms.add(new DoubleRoom());
        rooms.add(new SuiteRoom());
        // Initialize inventory
        RoomInventory inventory = new RoomInventory();
        // Initialize search service
        SearchService searchService = new SearchService(inventory);
        // Guest searches for available rooms
        searchService.searchAvailableRooms(rooms);
    }
}