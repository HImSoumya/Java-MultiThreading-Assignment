// 15. WAP to demonstrate synchronization using synchronized block.

class Counter {

    int count = 0;

    void increment() {

        synchronized (this) {
            count++;
            System.out.println(Thread.currentThread().getName()
                    + " Count = " + count);
        }
    }
}

class MyThread extends Thread {

    Counter c;

    MyThread(Counter c) {
        this.c = c;
    }

    @Override
    public void run() {
        for (int i = 1; i <= 5; i++) {
            c.increment();
        }
    }
}

public class Main {
    public static void main(String[] args) {

        Counter c = new Counter();

        MyThread t1 = new MyThread(c);
        MyThread t2 = new MyThread(c);

        t1.start();
        t2.start();
    }
}