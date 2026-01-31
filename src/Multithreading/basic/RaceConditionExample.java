package Multithreading.basic;


/*
Understanding Race Conditions
Definition and Cause of Race Conditions
A race condition occurs when two or more threads access shared data simultaneously,
and the final outcome depends on the sequence in which the threads execute. In other words,
the behavior of the program becomes unpredictable and inconsistent because of uncontrolled access to shared resources.

For instance, imagine a shared counter that multiple threads increment concurrently.
If the threads interleave their execution improperly, the counter's value might not reflect all increments accurately,
leading to incorrect results.

Race conditions typically arise when:

 - Threads share data or resources.
 - There is no proper coordination or synchronization between the threads accessing the shared data.

 Example Code: Incrementing a Shared Counter Without Synchronization

 */
public class RaceConditionExample {
    private static int counter =0;
    public static void main(String[] args) throws InterruptedException{

        Thread t1 = new Thread( () -> {
            for(int i=0; i<20000; i++){
                counter++;
            }
        });

        Thread t2 = new Thread( () -> {
            for (int i=0; i<20000; i++){
                counter++;
            }
        });

        t1.start();
        t2.start();

        //make main thread wait for t1, t2 to get completed

        t1.join();
        t2.join();

        System.out.println("counter is " + counter);
    }
}

/*
This discrepancy occurs because the counter++ operation is not atomic—it involves three steps:

- Reading the current value of counter.
- Incrementing the value.
- Writing the new value back to counter.

When two threads execute these steps simultaneously, their operations can interleave, causing some increments to be lost. For example:

- Thread 1 reads counter as 10.
- Thread 2 reads counter as 10 before Thread 1 writes the incremented value.
- Both threads increment the value to 11 and write it back, resulting in counter being 11 instead of 12.


 */