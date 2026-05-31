// 16. WAP to demonstrate static synchronization using class-level locking.

class Display {

    static synchronized void show(String msg) {
        for (int i = 1; i <= 5; i++) {
            System.out.println(msg);
        }
    }
}

class MyThread extends Thread {

    String msg;

    MyThread(String msg) {
        this.msg = msg;
    }

    @Override
    public void run() {
        Display.show(msg);
    }
}

public class Main {
    public static void main(String[] args) {

        MyThread t1 = new MyThread("Java");
        MyThread t2 = new MyThread("Python");

        t1.start();
        t2.start();
    }
}