// 14. WAP to demonstrate race condition without using synchronization.

class Counter {

    int count = 0;

    void increment() {   // Not synchronized
        count++;
    }
}

class MyThread extends Thread {

    Counter c;

    MyThread(Counter c) {
        this.c = c;
    }

    @Override
    public void run() {
        for (int i = 1; i <= 10000; i++) {
            c.increment();
        }
    }
}

public class Main {
    public static void main(String[] args) throws InterruptedException {

        Counter c = new Counter();

        MyThread t1 = new MyThread(c);
        MyThread t2 = new MyThread(c);

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println("Final Count = " + c.count);
    }
}