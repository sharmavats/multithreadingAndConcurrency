package Multithreading.advance.ReadWriteLock;

/*
1️⃣ What is ReadWriteLock?
Definition

ReadWriteLock allows multiple threads to read a shared resource concurrently,
but only one thread to write, and writing is mutually exclusive with reading.

- Part of java.util.concurrent.locks
- Most common implementation: ReentrantReadWriteLock

2️⃣ Why not just synchronized?

synchronized allows only one thread at a time, even for reads.

But in many real systems:

- Reads are very frequent
- Writes are rare

👉 ReadWriteLock improves performance & scalability.

3️⃣ Real-world use case

- Configuration cache
- In-memory data store
- Product catalog
- User session cache
- Price lookup system

 */
public class ReadWriteLockExample {
    public static void main(String[] args) {

        ProductCatalog catalog = new ProductCatalog();

        // Writer thread
        Thread writer = new Thread(() -> {
            catalog.addProduct(1, "Laptop");
        }, "Writer");

        // Reader threads
        Thread reader1 = new Thread(() -> {
            System.out.println(catalog.getProduct(1));
        }, "Reader-1");

        Thread reader2 = new Thread(() -> {
            System.out.println(catalog.getProduct(1));
        }, "Reader-2");

        writer.start();
        reader1.start();
        reader2.start();
    }
}

/*
Scenario 1: Multiple readers

- Reader-1 acquires read lock
- Reader-2 also acquires read lock
Both read simultaneously
✔ Allowed

Scenario 2: Writer enters

- Writer acquires write lock
- Blocks:
- All readers
- All other writers
✔ Only one writer allowed

Scenario 3: Writer active
- No reader can enter until writer releases lock
- ✔ Data consistency guaranteed

| Operation        | Allowed concurrently? |
| ---------------- | --------------------- |
| Multiple readers | ✅ Yes                 |
| Multiple writers | ❌ No                  |
| Reader + writer  | ❌ No                  |

 */

