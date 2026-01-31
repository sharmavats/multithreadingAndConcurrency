package Multithreading.basic.locks.objectLocks;

/*
A synchronized method allows only one thread to execute the method at a time on the same object.
Example: A Ticket Booking System
Imagine a movie theater where only one ticket can be booked at a time for a particular seat.

How It Works: When a thread calls bookTicket, it acquires an intrinsic lock on the object,
preventing other threads from accessing the synchronized method on the same object simultaneously.
 */
public class TicketBooking {
    private int seatsAvailable = 10;

    public synchronized void bookTicket() {
        if (seatsAvailable > 0) {
            seatsAvailable--;
            System.out.println("Ticket booked successfully!");
        } else {
            System.out.println("No seats available!");
        }
    }
}