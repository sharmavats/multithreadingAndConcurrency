package Multithreading.basic.producerConsumer;

import java.util.LinkedList;
import java.util.Queue;

/*
🔑 Revision Notes (quick recap)

- synchronized(this) → object-level lock
- wait() → releases lock + pauses thread
- notify() → wakes one waiting thread
- Producer waits when buffer is full
- Consumer waits when buffer is empty
-while used to handle spurious wakeups
- Both threads coordinate using same object monitor

This class demonstrates producer–consumer coordination using object-level synchronization and wait/notify
for efficient inter-thread communication.
 */

/**
 * Producer-Consumer example using wait() and notify()
 * Demonstrates inter-thread communication with object-level locking
 */
public class ProducerConsumer {

    // Shared buffer between producer and consumer
    private final Queue<Integer> buffer = new LinkedList<>();

    // Maximum capacity of the buffer (bounded buffer)
    private final int MAX_SIZE = 5;

    /**
     * Producer method
     * Produces integer values and adds them to the buffer
     */
    public void produce() throws InterruptedException {
        int value = 0;

        // Producer runs continuously
        while (true) {

            // Synchronize on the current object (object-level lock)
            synchronized (this) {

                // If buffer is full, producer cannot add more items
                // Producer releases the lock and waits
                while (buffer.size() == MAX_SIZE) {
                    wait(); // Releases lock and enters WAITING state
                }

                // Add value to buffer when space is available
                buffer.add(value);
                System.out.println("Produced: " + value);
                value++;

                // Notify one waiting consumer that data is available
                notify();
            }

            // Simulate time taken to produce an item
            Thread.sleep(500);
        }
    }

    /**
     * Consumer method
     * Consumes integer values from the buffer
     */
    public void consume() throws InterruptedException {

        // Consumer runs continuously
        while (true) {

            // Synchronize on the same object used by producer
            synchronized (this) {

                // If buffer is empty, consumer cannot consume
                // Consumer releases the lock and waits
                while (buffer.isEmpty()) {
                    wait(); // Releases lock and enters WAITING state
                }

                // Remove item from buffer when data is available
                int value = buffer.poll();
                System.out.println("Consumed: " + value);

                // Notify one waiting producer that space is available
                notify();
            }

            // Simulate time taken to consume an item
            Thread.sleep(500);
        }
    }

    /**
     * Main method
     * Creates producer and consumer threads sharing the same object
     */
    public static void main(String[] args) {

        // Shared ProducerConsumer object (shared lock & buffer)
        ProducerConsumer pc = new ProducerConsumer();

        // Producer thread
        Thread producer = new Thread(() -> {
            try {
                pc.produce();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        });

        // Consumer thread
        Thread consumer = new Thread(() -> {
            try {
                pc.consume();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        });

        // Start both threads
        producer.start();
        consumer.start();
    }
}
