package Multithreading.basic;

/*
Using Runnable (Without Lambda)
The Runnable interface provides a structured way to define the behavior of a thread while separating the task logic from the thread management. To use it, you implement the run() method, encapsulate your task logic there, and pass an instance of the Runnable implementation to a Thread object. This approach is particularly useful when your class needs to extend another class, as it avoids the restriction of single inheritance in Java.

Code Example: Printing Numbers in a Separate Thread
 */

public class runnableExample {

    public static void main(String[] args) {
        Runnable r = new Runnable() {
            @Override
            public void run() {
                for (int i = 0; i < 10; i++) {
                    System.out.println("Thread: " + i);
                    try {
                        Thread.sleep(1000); // Simulate work
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }
            }
        };
        Thread t = new Thread(r);
        t.start();

        for (int i = 0; i < 10; i++) {
            System.out.println("Main: " + i);
            try {
                Thread.sleep(500); // Simulate work
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
    }

    /*
    This example highlights how tasks defined using Runnable are managed by a Thread instance.
    The Runnable approach is preferred in most cases due to its flexibility and clear separation of concerns.
     */
