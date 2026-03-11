package service;

import rooms.Room;
import inventory.RoomInventory;
import java.util.List;
/**
 * Handles read-only search operations for guests.
 * Retrieves available room options without modifying system state.
 */
public class SearchService {
    private RoomInventory inventory;
    public SearchService(RoomInventory inventory) {
        this.inventory = inventory;
    }
    public void searchAvailableRooms(List<Room> rooms) {
        System.out.println("\n--- Available Rooms ---");
        for (Room room : rooms) {
            int available = inventory.getAvailability(room.getRoomType());
            // Defensive check: only display rooms with availability
            if (available > 0) {
                room.displayRoomDetails();
                System.out.println("Available: " + available);
                System.out.println("-----------------------");
            }
        }
    }
}