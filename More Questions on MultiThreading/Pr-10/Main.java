// 10. WAP to demonstrate `join()` method where one thread waits for another thread to complete.

class MyThread extends Thread {

    @Override
    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println("Child Thread : " + i);
        }
    }
}

public class Main {
    public static void main(String[] args) {

        MyThread t1 = new MyThread();

        t1.start();

        try {
            t1.join();  
        } catch (InterruptedException e) {
            System.out.println(e);
        }

        System.out.println("Main Thread Finished");
    }
}