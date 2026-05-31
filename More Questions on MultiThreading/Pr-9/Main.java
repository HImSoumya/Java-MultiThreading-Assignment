// 9. WAP to demonstrate `yield()` method and observe CPU sharing between threads.

class MyThread extends Thread {

    public MyThread(String name) {
        super(name);
    }

    @Override
    public void run() {
        for (int i = 1; i <= 5; i++) {

            System.out.println(getName() + " : " + i);

            Thread.yield(); 
        }
    }
}

public class Main {
    public static void main(String[] args) {

        MyThread t1 = new MyThread("Thread-A");
        MyThread t2 = new MyThread("Thread-B");

        t1.start();
        t2.start();
    }
}