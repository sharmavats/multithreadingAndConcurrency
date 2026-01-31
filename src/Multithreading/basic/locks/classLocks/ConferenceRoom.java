package Multithreading.basic.locks.classLocks;
/*
When a method is static and synchronized, only one thread can execute that
method across all instances of the class.

Example: A Global Conference Room Booking System
Imagine a global company with a conference room that can be booked by
employees from any branch.

How It Works: Any thread attempting to call bookRoom must acquire the
lock on the ConferenceRoom class itself, not on an instance.
 */
public class ConferenceRoom {
    private static int roomsAvailable = 5;

    public static synchronized void bookRoom() {
        if (roomsAvailable > 0) {
            roomsAvailable--;
            System.out.println("Room booked successfully!");
        } else {
            System.out.println("No rooms available!");
        }
    }
}
