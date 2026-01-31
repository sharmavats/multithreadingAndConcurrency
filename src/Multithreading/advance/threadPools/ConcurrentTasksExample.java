package Multithreading.advance.threadPools;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
/*
Four threads execute tasks concurrently, reducing execution time for a batch of tasks.
 */
public class ConcurrentTasksExample {
    public static void main(String[] args) {
        ExecutorService executor = Executors.newFixedThreadPool(4);

        for (int i = 1; i <= 8; i++) {
            final int taskId = i;
            executor.execute(() -> {
                System.out.println("Task " + taskId + " is executed by " + Thread.currentThread().getName());
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            });
        }

        executor.shutdown();
    }
}
