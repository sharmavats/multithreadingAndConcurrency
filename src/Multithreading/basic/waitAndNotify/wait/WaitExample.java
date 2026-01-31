package Multithreading.basic.waitAndNotify.wait;
/*
wait() causes the current thread to release the intrinsic lock of the object and enter the
WAITING state until another thread calls notify() or notifyAll() on the same object.

Key points

- Defined in java.lang.Object
- Must be called inside a synchronized block/method
- Releases the object lock
- Used for inter-thread communication
 */
public class WaitExample {
    public static void main(String[] args) {
        Task task = new Task();

        Thread worker = new Thread(() -> {
            try {
                task.waitForCompletion();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }, "Worker");

        worker.start();
    }
}

