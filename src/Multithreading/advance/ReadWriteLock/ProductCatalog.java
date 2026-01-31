package Multithreading.advance.ReadWriteLock;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

class ProductCatalog {

    private final Map<Integer, String> products = new HashMap<>();

    // ReadWriteLock instance
    private final ReadWriteLock lock = new ReentrantReadWriteLock();

    // Read lock
    public String getProduct(int id) {
        lock.readLock().lock();
        try {
            System.out.println(Thread.currentThread().getName() + " reading product");
            return products.get(id);
        } finally {
            lock.readLock().unlock();
        }
    }

    // Write lock
    public void addProduct(int id, String name) {
        lock.writeLock().lock();
        try {
            System.out.println(Thread.currentThread().getName() + " writing product");
            products.put(id, name);
        } finally {
            lock.writeLock().unlock();
        }
    }
}

