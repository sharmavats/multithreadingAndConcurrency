package Multithreading.advance.semaphore;
import java.util.concurrent.Semaphore;

/*
What is Semaphore? (Definition)

A Semaphore is a synchronization mechanism that controls access to a limited number of shared resources by maintaining a fixed number of permits.

- A thread must acquire a permit before accessing the resource
- After finishing, it must release the permit
- If no permits are available, the thread waits

Real-World Analogy 🚗

Think of parking slots:
- Parking lot has 3 slots
- Only 3 cars can park at a time
- Others must wait until a car leaves

➡️ Parking slots = permits
➡️ Parking guard = Semaphore

| Term               | Meaning                               |
| ------------------ | ------------------------------------- |
| Permit             | Permission to access resource         |
| acquire()          | Take a permit (may block)             |
| release()          | Return a permit                       |
| Fair semaphore     | Threads acquire permits in FIFO order |
| Non-fair semaphore | No ordering guarantee (faster)        |

 */
public class PrintingQueue {
    private final Semaphore semaphore;

    public PrintingQueue(int availablePrinters){
        semaphore = new Semaphore(availablePrinters);
    }

    public void printJob(String document){
        try{
            semaphore.acquire();
            System.out.println(Thread.currentThread().getName() + " is printing: " + document);
            Thread.sleep((long) (Math.random() * 1000));
            System.out.println(Thread.currentThread().getName() + " has finished printing.");
        }catch(InterruptedException e){
            e.printStackTrace();
        } finally{
            semaphore.release();
        }
    }

    public static void main(String[] args){
        PrintingQueue queue = new PrintingQueue(2);
        Runnable printTask = () -> {
            queue.printJob("Document " + Thread.currentThread().getName());
        };

        for (int i = 0; i < 5; i++) {
            new Thread(printTask, "Thread " + i).start();
        }
    }
}
