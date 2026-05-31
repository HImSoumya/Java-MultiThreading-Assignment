// 17. WAP to create a deadlock situation using two synchronized resources.

class Resource1 {
}

class Resource2 {
}

public class Main {

    public static void main(String[] args) {

        Resource1 r1 = new Resource1();
        Resource2 r2 = new Resource2();

        Thread t1 = new Thread(() -> {

            synchronized (r1) {
                System.out.println("Thread-1 locked Resource1");

                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }

                synchronized (r2) {
                    System.out.println("Thread-1 locked Resource2");
                }
            }
        });

        Thread t2 = new Thread(() -> {

            synchronized (r2) {
                System.out.println("Thread-2 locked Resource2");

                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }

                synchronized (r1) {
                    System.out.println("Thread-2 locked Resource1");
                }
            }
        });

        t1.start();
        t2.start();
    }
}