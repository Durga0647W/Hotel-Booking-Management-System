package service;

import model.Reservation;

import java.util.LinkedList;
import java.util.Queue;

/**
 * Manages incoming booking requests using a FIFO queue.
 */
public class BookingRequestQueue {

    private Queue<Reservation> requestQueue;

    public BookingRequestQueue() {
        requestQueue = new LinkedList<>();
    }

    // Add new booking request
    public void addRequest(Reservation reservation) {

        requestQueue.offer(reservation);
        System.out.println("Booking request added to queue:");
        reservation.displayReservation();
    }

    // Display all queued requests
    public void displayQueue() {

        System.out.println("\n--- Current Booking Request Queue ---");

        for (Reservation r : requestQueue) {
            r.displayReservation();
        }
    }
    public Queue<Reservation> getQueue() {
        return requestQueue;
    }
}