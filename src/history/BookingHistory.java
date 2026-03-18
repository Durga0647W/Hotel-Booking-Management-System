package history;

import model.Reservation;
import java.util.*;

/**
 * Stores confirmed bookings in insertion order.
 */
public class BookingHistory {

    private List<Reservation> confirmedBookings;

    public BookingHistory() {
        confirmedBookings = new ArrayList<>();
    }

    // Add confirmed booking
    public void addBooking(Reservation reservation) {
        confirmedBookings.add(reservation);
    }

    // Get all bookings
    public List<Reservation> getBookings() {
        return confirmedBookings;
    }

    // Display history
    public void displayHistory() {

        System.out.println("\n===== Booking History =====");

        for (Reservation r : confirmedBookings) {
            r.displayReservation();
        }
    }
}