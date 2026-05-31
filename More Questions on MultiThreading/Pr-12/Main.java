// 12. WAP to demonstrate thread lifecycle using `getState()` method.

class MyThread extends Thread {

    @Override
    public void run() {
        System.out.println("Thread is running...");
    }
}

public class Main {
    public static void main(String[] args) {

        MyThread t1 = new MyThread();

        System.out.println("State after creation: " + t1.getState());

        t1.start();

        System.out.println("State after start(): " + t1.getState());

        try {
            t1.join();
        } catch (InterruptedException e) {
            System.out.println(e);
        }

        System.out.println("State after completion: " + t1.getState());
    }
}