package Multithreading.basic.waitAndNotify.notify;

/*
Definition

notify() wakes up one waiting thread that is waiting on the same object’s monitor.

Key points
- Does not release the lock immediately
- Lock is released only when synchronized block exits
- Woken thread must re-acquire the lock before proceeding


What happens?

- Listener waits and releases lock
- Notifier acquires lock
- Calls notify()
- Listener wakes up after lock is released
- Listener resumes execution
 */
public class NotifyExample {
    public static void main(String[] args) throws InterruptedException {
        Signal signal = new Signal();

        Thread listener = new Thread(() -> {
            try {
                signal.waitForSignal();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }, "Listener");

        Thread notifier = new Thread(() -> {
            signal.sendSignal();
        }, "Notifier");

        listener.start();
        Thread.sleep(1000); // ensure listener waits
        notifier.start();
    }
}
