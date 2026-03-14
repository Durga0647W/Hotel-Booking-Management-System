import rooms.*;
import inventory.*;
import service.*;
import model.*;
public static void main(String[] args) {

    System.out.println("===== Hotel Booking System v1.0 =====");

    // UC-2: Room objects
    Room single = new SingleRoom();
    Room doubleRoom = new DoubleRoom();
    Room suite = new SuiteRoom();

    // UC-3: Inventory
    RoomInventory inventory = new RoomInventory();

    // UC-4: Search available rooms
    SearchService search = new SearchService(inventory);

    List<Room> rooms = new ArrayList<>();
    rooms.add(single);
    rooms.add(doubleRoom);
    rooms.add(suite);

    search.searchAvailableRooms(rooms);

    // UC-5: Booking queue
    BookingRequestQueue bookingQueue = new BookingRequestQueue();

    bookingQueue.addRequest(new Reservation("Alice","Single Room"));
    bookingQueue.addRequest(new Reservation("Bob","Double Room"));
    bookingQueue.addRequest(new Reservation("Charlie","Suite Room"));

    bookingQueue.displayQueue();
}