package history;

import model.Reservation;
import java.util.*;

/**
 * Generates reports from booking history.
 */
public class BookingReportService {

    public void generateSummary(List<Reservation> bookings) {

        System.out.println("\n===== Booking Summary Report =====");

        Map<String, Integer> report = new HashMap<>();

        for (Reservation r : bookings) {
            String roomType = r.getRoomType();
            report.put(roomType, report.getOrDefault(roomType, 0) + 1);
        }

        for (Map.Entry<String, Integer> entry : report.entrySet()) {
            System.out.println(entry.getKey() + " Bookings: " + entry.getValue());
        }
    }
}