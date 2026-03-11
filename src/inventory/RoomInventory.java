package inventory;

import java.util.HashMap;
import java.util.Map;

/**
 * Manages centralized room availability using HashMap.
 * Acts as the single source of truth for room inventory.
 */
public class RoomInventory {

    private Map<String, Integer> availability;

    // Constructor initializes inventory
    public RoomInventory() {

        availability = new HashMap<>();

        availability.put("Single Room", 5);
        availability.put("Double Room", 3);
        availability.put("Suite Room", 2);
    }

    // Retrieve availability of a room type
    public int getAvailability(String roomType) {
        return availability.getOrDefault(roomType, 0);
    }

    // Update availability (increase or decrease)
    public void updateAvailability(String roomType, int newCount) {
        availability.put(roomType, newCount);
    }

    // Display entire inventory
    public void displayInventory() {

        System.out.println("\n----- Current Room Inventory -----");

        for (Map.Entry<String, Integer> entry : availability.entrySet()) {
            System.out.println(entry.getKey() + " Available: " + entry.getValue());
        }
    }
}