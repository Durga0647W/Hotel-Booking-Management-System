import rooms.*;

public class HotelBookingApp {

    public static void main(String[] args) {

        System.out.println("===== Hotel Booking System =====");

        Room single = new SingleRoom();
        Room doubleRoom = new DoubleRoom();
        Room suite = new SuiteRoom();

        single.displayRoomDetails();
        doubleRoom.displayRoomDetails();
        suite.displayRoomDetails();
    }
}