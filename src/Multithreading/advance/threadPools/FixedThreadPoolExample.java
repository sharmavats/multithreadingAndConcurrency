package Multithreading.advance.threadPools;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadPoolExecutor;
/*
The Executors utility class provides factory methods to create different types of thread
pools tailored to specific use cases.

Fixed Thread Pool
A fixed thread pool has a predefined number of threads. If all threads are busy,
new tasks are queued until a thread becomes available.

Motivation and Use Case:

- Useful when the number of tasks is predictable.
- Ideal for applications with a fixed number of threads, such as handling database connections.
 */
public class FixedThreadPoolExample {
    public static void main(String[] args) {
        ExecutorService executor = Executors.newFixedThreadPool(3);
        Runnable r = () -> {
            System.out.println(Thread.currentThread().getName() + " is executing a task.");
            try{
                Thread.sleep(1000);
            }catch(InterruptedException ex){
                ex.printStackTrace();
            }
        };

        for (int i=1; i<=6; i++){
            executor.execute(r);
        }
    }
}
