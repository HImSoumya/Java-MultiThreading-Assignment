// WAP to create a thread using the Thread class and another using the Runnable interface.
class MyThread extends Thread {
    @Override
    public void run() {
        int[] arr1 = { 100, 200, 300, 400, 500, 600, 700, 800, 900, 1000 };

        for (int i = 0; i < arr1.length; i++) {
            System.out.println("Element of arr1: " + arr1[i]);
        }
    }
}

class MyRunnable implements Runnable {
    @Override
    public void run() {
        int[] arr2 = { 1, 2, 3, 4, 5, 6, 7, 8, 9, 10 };

        for (int i = 0; i < arr2.length; i++) {
            System.out.println("Element of arr2: " + arr2[i]);
        }
    }
}

public class Main {
    public static void main(String[] args) {
        System.out.println("main start...");

        MyThread th1 = new MyThread();
        th1.start();

        MyRunnable mr = new MyRunnable();
        Thread th2 = new Thread(mr);
        th2.start();

        System.out.println("main end...");
    }
}
