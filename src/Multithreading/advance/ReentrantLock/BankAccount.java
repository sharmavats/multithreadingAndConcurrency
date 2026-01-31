package Multithreading.advance.ReentrantLock;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/*
ReentrantLock: Explanation
- ReentrantLock is part of the java.util.concurrent.locks package and provides an explicit locking mechanism.
- Unlike synchronized, it offers additional features such as:
1. Fairness: Ensures threads acquire locks in the order they request them.
2. Try-Lock: Non-blocking attempts to acquire a lock.
3. Interruptible Lock Acquisition: Allows a thread to stop waiting for a lock if interrupted.


Motivation and Explanation:

- This example demonstrates thread-safe deposit and withdrawal operations using ReentrantLock.
- The lock() and unlock() methods ensure exclusive access to the critical section.
- Properly handling locks with try-finally prevents deadlocks in case of exceptions.
 */
public class BankAccount {
    private int balance;
    private final Lock lock = new ReentrantLock();

    public BankAccount(int initialBalance) {
        this.balance = initialBalance;
    }

    public void deposit(int amount) {
        lock.lock();
        try {
            balance += amount;
            System.out.println(Thread.currentThread().getName() + " deposited " + amount);
        } finally {
            lock.unlock();
        }
    }

    public void withdraw(int amount) {
        lock.lock();
        try {
            if (balance >= amount) {
                balance -= amount;
                System.out.println(Thread.currentThread().getName() + " withdrew " + amount);
            } else {
                System.out.println(Thread.currentThread().getName() + " insufficient balance.");
            }
        } finally {
            lock.unlock();
        }
    }

    public static void main(String[] args) {
        BankAccount account = new BankAccount(1000);

        Runnable depositTask = () -> {
            for (int i = 0; i < 3; i++) {
                account.deposit(100);
            }
        };

        Runnable withdrawTask = () -> {
            for (int i = 0; i < 3; i++) {
                account.withdraw(150);
            }
        };

        Thread t1 = new Thread(depositTask, "Thread 1");
        Thread t2 = new Thread(withdrawTask, "Thread 2");

        t1.start();
        t2.start();
    }
}

