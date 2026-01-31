package Multithreading.basic;

/*
The synchronized keyword in Java is the cornerstone of thread synchronization, ensuring that only one thread can
execute a critical section of code at a time. This is achieved through the use of intrinsic locks, also known
as monitor locks.

What Are Intrinsic Locks?
In Java, intrinsic locks (also known as monitor locks) are built-in mechanisms that control access to synchronized blocks and methods.
 Every object in Java is associated with an intrinsic lock, ensuring that only one thread can execute a synchronized method or block
 on that object at any given time. Intrinsic locks are automatically acquired and released by the JVM when entering or exiting synchronized code.

 When a thread enters a synchronized block or method, it acquires the intrinsic lock of the object being synchronized on.
 Once the thread exits the block or method, the lock is released, allowing other threads to acquire it.



Object Locks vs. Class Locks
Intrinsic locks can be categorized into two types based on their scope:

Object Locks: Each instance of a class has its own intrinsic lock. When a thread synchronizes on an instance
(e.g., by using a synchronized instance method or block), it acquires the intrinsic lock of that specific object.
Other threads cannot execute synchronized blocks or methods on the same object until the lock is released.

Example:

 */
public class SynchronizedObjectLocksExample {
    public synchronized void instanceMethod() {
        // Intrinsic lock on the current instance (this)
    }

    public void anotherMethod() {
        synchronized (this) {
            // Also acquires the intrinsic lock on the current instance
        }
    }
}
