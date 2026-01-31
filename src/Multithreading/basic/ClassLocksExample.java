package Multithreading.basic;

/*
Class Locks: A class itself also has an intrinsic lock, which is associated with its Class object.
Synchronizing on static methods or synchronized blocks using the class object (Example.class) acquires the class-level lock.
This prevents other threads from executing static synchronized methods or blocks on the same class.
 */
public class ClassLocksExample {
    public static synchronized void staticMethod() {
        // Intrinsic lock on the Example.class
    }

    public void anotherStaticMethod() {
        synchronized (ClassLocksExample.class) {
            // Also acquires the intrinsic lock on Example.class
        }
    }
}

/*
The class-level lock is independent of the object-level locks, meaning threads can execute synchronized instance methods concurrently
with synchronized static methods, as they are governed by different locks.
 */
