package Multithreading.advance.threadPools;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
/*
A scheduled thread pool allows scheduling tasks with a fixed delay or periodically.

Motivation and Use Case:

- Useful for tasks that must run periodically or after a delay.
- Examples include scheduled reporting or periodic cache cleanup.

 */
public class ScheduledThreadPoolExample {
    public static void main(String[] args){
        ScheduledExecutorService executorService = Executors.newSingleThreadScheduledExecutor();

        Runnable task = () -> {
            System.out.println(Thread.currentThread().getName() + "is executing a scheduled task.");
        };

        executorService.schedule(task, 3, TimeUnit.SECONDS); // Schedule after 3 seconds
        executorService.scheduleAtFixedRate(task, 1, 2, TimeUnit.SECONDS); // Periodic execution

        // Uncomment the following line to stop periodic tasks after some time
        // scheduler.shutdown();
    }
}
