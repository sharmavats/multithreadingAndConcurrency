package Multithreading.advance.threadPools;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/*
Cached Thread Pool
A cached thread pool creates new threads as needed and reuses previously constructed threads when available.
Threads that remain idle for a certain period are terminated.

Motivation and Use Case:

- Suitable for applications with many short-lived asynchronous tasks.
- Examples include serving HTTP requests or processing messages in a queue.
 */
public class cachedThreadPool {
    public static void main(String[] args){
        ExecutorService executor = Executors.newCachedThreadPool();

        Runnable task = () -> {
            System.out.println(Thread.currentThread().getName() + " is executing a task.");
            try{
                Thread.sleep(1000);
            } catch (InterruptedException e){
                e.printStackTrace();
            }
        };

        for (int i =1; i<10; i++){
            executor.execute(task);
        }

    }
}
