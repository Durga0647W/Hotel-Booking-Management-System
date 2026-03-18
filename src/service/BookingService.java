package service;

import inventory.RoomInventory;
import model.Reservation;
import history.BookingHistory;

import java.util.*;

/**
 * Handles booking confirmation and room allocation.
 * Prevents double booking and keeps inventory consistent.
 */
public class  BookingService {

    private BookingHistory history;
    private RoomInventory inventory;

    // Maps room type -> assigned room IDs
    private Map<String, Set<String>> allocatedRooms;

    // Tracks all used room IDs
    private Set<String> usedRoomIds;

    public BookingService(RoomInventory inventory, BookingHistory history) {
        this.inventory = inventory;
        this.allocatedRooms = new HashMap<>();
        this.history = history;
        this.usedRoomIds = new HashSet<>();
    }

    public void processBookingQueue(Queue<Reservation> requestQueue) {

        while (!requestQueue.isEmpty()) {

            Reservation request = requestQueue.poll();

            String roomType = request.getRoomType();

            int available = inventory.getAvailability(roomType);

            if (available <= 0) {
                System.out.println("Booking failed for " + request.getGuestName()
                        + " (No " + roomType + " available)");
                continue;
            }
            String roomId = generateRoomId(roomType);

            usedRoomIds.add(roomId);

            allocatedRooms
                    .computeIfAbsent(roomType, k -> new HashSet<>())
                    .add(roomId);

            inventory.updateAvailability(roomType, available - 1);

            System.out.println("Booking confirmed for "
                    + request.getGuestName()
                    + " → Room ID: " + roomId);
            history.addBooking(request);
        }
    }

    private String generateRoomId(String roomType) {

        String roomId;

        do {
            roomId = roomType.substring(0, 2).toUpperCase() + new Random().nextInt(1000);
        } while (usedRoomIds.contains(roomId));

        return roomId;
    }
}