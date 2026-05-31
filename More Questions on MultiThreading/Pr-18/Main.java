// 18. WAP to interrupt a sleeping thread using `interrupt()` method.
class MyThread extends Thread {

    @Override
    public void run() {

        try {
            System.out.println("Thread is going to sleep...");

            Thread.sleep(5000);

            System.out.println("Thread woke up normally");

        } catch (InterruptedException e) {
            System.out.println("Thread was interrupted!");
        }
    }
}

public class Main {

    public static void main(String[] args) {

        MyThread t1 = new MyThread();

        t1.start();

        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            System.out.println(e);
        }

        t1.interrupt();
    }
}