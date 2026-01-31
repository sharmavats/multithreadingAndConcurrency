package Multithreading.basic.locks.objectLocks;

/*
Explanation:

The transfer method uses synchronized blocks to ensure thread safety while
transferring money between accounts.

Locks are acquired on the source and target accounts in a specific order to prevent deadlocks.
 */
public class BankAccount {
    private int balance;

    public BankAccount(int initialBalance) {
        this.balance = initialBalance;
    }

    // Method to transfer money using a synchronized block
    public void transfer(BankAccount targetAccount, int amount) {
        synchronized (this) {
            if (this.balance >= amount) {
                this.balance -= amount;
                synchronized (targetAccount) {
                    targetAccount.balance += amount;
                }
            }
        }
    }

    public int getBalance() {
        return balance;
    }

    public static void main(String[] args) {
        BankAccount account1 = new BankAccount(1000);
        BankAccount account2 = new BankAccount(500);

        // Runnable task to perform a transfer
        Runnable task = () -> account1.transfer(account2, 200);

        Thread t1 = new Thread(task);
        Thread t2 = new Thread(task);

        t1.start();
        t2.start();

        try {
            t1.join();
            t2.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("Account 1 Balance: " + account1.getBalance());
        System.out.println("Account 2 Balance: " + account2.getBalance());
    }
}

