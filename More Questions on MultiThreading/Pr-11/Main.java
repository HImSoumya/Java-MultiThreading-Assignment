// 11. WAP to create and execute a daemon thread using `setDaemon(true)`.

class MyDaemonThread extends Thread {

    @Override
    public void run() {
        while (true) {
            System.out.println("Daemon Thread is running...");
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                System.out.println(e);
            }
        }
    }
}

public class Main {
    public static void main(String[] args) {

        MyDaemonThread t1 = new MyDaemonThread();

        t1.setDaemon(true);  

        t1.start();

        System.out.println("Main Thread Started");

        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            System.out.println(e);
        }

        System.out.println("Main Thread Finished");
    }
}