package Multithreading.basic;

/*
Explanation:

The increment() and getCounter() methods are synchronized to prevent race conditions.

Multiple threads increment the shared counter, but synchronization ensures that the final value is consistent.
 */
public class SharedCounter {
    private int counter =0;

    public synchronized void increment(){
        counter++;
    }

    public synchronized void decrement(){
        counter--;
    }

    public synchronized int getCounter(){
        return counter;
    }

    public static void main(String[] args){
        SharedCounter sharedCounter = new SharedCounter();

        // Runnable task to increment the counter
        Runnable task = () -> {
            for (int i = 0; i < 10000; i++) {
                sharedCounter.increment();
            }
        };

        // Creating and starting multiple threads
        Thread t1 = new Thread(task);
        Thread t2 = new Thread(task);

        t1.start();
        t2.start();

        try {
            t1.join();
            t2.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("Final Counter Value: " + sharedCounter.getCounter());
    }
}
