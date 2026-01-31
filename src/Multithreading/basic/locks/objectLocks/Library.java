package Multithreading.basic.locks.objectLocks;
/*
A synchronized block provides finer control, allowing synchronization of specific parts of a method.

Example: A Shared Library System
Consider a library where multiple students can borrow books,
but only one student can update the library catalog at a time.


How It Works:
The synchronized block (synchronized (this)) allows only one thread at a
time to execute the block of code related to borrowing a book.
Other non-synchronized parts of the method can be accessed by multiple threads simultaneously.
 */
public class Library {
    private int booksAvailable = 100;

    public void borrowBook() {
        synchronized (this) {
            if (booksAvailable > 0) {
                booksAvailable--;
                System.out.println("Book borrowed successfully!");
            } else {
                System.out.println("No books available!");
            }
        }
        // Other non-synchronized code here
    }
}
