package Multithreading.advance.CountDownLatch;

import java.util.concurrent.CountDownLatch;
/*
Explanation
- A CountDownLatch waits for a specific number of threads to complete their tasks before continuing.
- The latch counts down with each countDown() call and releases waiting threads when the count reaches zero.

Use Cases
- Ensuring all initialization tasks complete before starting a system.

The CountDownLatch ensures the system waits for all initialization tasks to finish before proceeding.

Primitive	        Key Feature	                            Best Use Case
ReentrantLock	    Explicit locking with fairness	        Fine-grained control over locking
ReadWriteLock	    Separate locks for reads/writes	        High read-to-write ratio
CyclicBarrier	    Synchronize multiple threads	        Coordinating phases of computation
Semaphore	        Limit concurrent resource access	    Managing a pool of limited resources
CountDownLatch	    Wait for threads to finish	            Ensuring all tasks complete before proceeding
 */
public class SystemInitialization {
    public static void main(String[] args) throws InterruptedException {
        int numTasks = 3;
        CountDownLatch latch = new CountDownLatch(numTasks);

        Runnable initTask = () -> {
            try {
                System.out.println(Thread.currentThread().getName() + " is initializing...");
                Thread.sleep((long) (Math.random() * 1000));
                System.out.println(Thread.currentThread().getName() + " initialization complete.");
            } catch (InterruptedException e) {
                e.printStackTrace();
            } finally {
                latch.countDown();
            }
        };

        for (int i = 0; i < numTasks; i++) {
            new Thread(initTask).start();
        }

        latch.await();
        System.out.println("All initialization tasks complete. System is starting...");
    }
}

