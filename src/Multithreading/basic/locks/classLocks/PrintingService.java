package Multithreading.basic.locks.classLocks;

/*
You can also synchronize a specific block of code using the class literal,
providing more granular control.

Example: A Global Printing Service
Consider a company with a centralized printing service shared across multiple departments.

How It Works:
The synchronized block (synchronized (PrintingService.class)) locks on the class,
not the instance, ensuring that only one thread at a time can execute the block related to printing.
 */
public class PrintingService {
    private static int printCredits = 1000;

    public void printDocument() {
        synchronized (PrintingService.class) {
            if (printCredits > 0) {
                printCredits--;
                System.out.println("Document printed successfully!");
            } else {
                System.out.println("No print credits available!");
            }
        }
        // Other non-synchronized code here
    }
}
