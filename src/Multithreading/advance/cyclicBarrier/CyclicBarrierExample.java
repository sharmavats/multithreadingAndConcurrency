package Multithreading.advance.cyclicBarrier;
import java.util.concurrent.BrokenBarrierException;
import java.util.concurrent.CyclicBarrier;
/*
What is CyclicBarrier? (Definition)

CyclicBarrier is a synchronization aid that allows a fixed number of threads to wait for each other at a common point (barrier)
 before continuing execution.

- Once all threads reach the barrier, it is released, and
- The barrier is reset automatically, so it can be reused (cyclic).

Why is it called Cyclic?

- Because after releasing threads, it goes back to the initial state and can be used again for the next cycle.
- Unlike CountDownLatch, which is one-time use, CyclicBarrier is reusable.


Real-World Analogy 🚌

- Imagine 4 friends planning a trip:
- Everyone travels separately
- All must meet at the bus stop
- Bus leaves only when all arrive
- After reaching the destination, they can repeat the same process for return
- That meeting point = CyclicBarrier


Key Points (Interview Gold)

- Threads call await()
- Threads block until required count is reached
- Optional barrier action runs once, before threads continue
- Automatically resets after release
- Used in parallel processing phases

 */
public class CyclicBarrierExample {

    public static void main(String[] args) {
        int noOfWorkers =3;
        CyclicBarrier barrier = new CyclicBarrier(noOfWorkers, ()-> {
            System.out.println("all threads reached at barrier, proceeding...");
        });

        Runnable task = () -> {
            try{
                System.out.print(Thread.currentThread().getName() + " is performing");
                Thread.sleep((long)Math.random()*1000);
                System.out.println(Thread.currentThread().getName() + " has reached the barrier.");
                barrier.await();
            }catch(InterruptedException | BrokenBarrierException ex){
                ex.printStackTrace();
            }
        };

        for(int i=0; i < noOfWorkers; i++){
            new Thread(task).start();
        }
    }

}
