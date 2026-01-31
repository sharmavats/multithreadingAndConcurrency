package Multithreading.basic.waitAndNotify.wait;

class Task {
    private boolean completed = false;

    public synchronized void waitForCompletion() throws InterruptedException {
        System.out.println(Thread.currentThread().getName() + " waiting...");
        while (!completed) {
            wait(); // releases lock and waits
        }
        System.out.println(Thread.currentThread().getName() + " resumed!");
    }

    public synchronized void completeTask() {
        completed = true;
        notify();
    }
}

