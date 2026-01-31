package Multithreading.basic.waitAndNotify.notify;

class Signal {
    public synchronized void sendSignal() {
        System.out.println(Thread.currentThread().getName() + " sending signal...");
        notify();
    }

    public synchronized void waitForSignal() throws InterruptedException {
        System.out.println(Thread.currentThread().getName() + " waiting for signal...");
        wait();
        System.out.println(Thread.currentThread().getName() + " received signal!");
    }
}

