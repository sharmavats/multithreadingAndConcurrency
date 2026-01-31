package Multithreading.advance.threadPools;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
/*
A single thread executor uses a single thread to execute tasks sequentially.
If a task fails, it ensures subsequent tasks are not affected.

Motivation and Use Case:

- Ensures tasks are executed one at a time in order.
- Useful for logging, event handling, or single-threaded UI tasks.
 */
public class SingleThreadExecutorExample {
    public static void main(String[] args) {
        ExecutorService executor = Executors.newSingleThreadExecutor();

        Runnable task = () -> {
            System.out.println(Thread.currentThread().getName() + " is executing a task.");
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        };

        for (int i = 1; i <= 5; i++) {
            executor.execute(task);
        }

        executor.shutdown();
    }
}
