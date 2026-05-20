// WAP to create two threads where one thread prints even numbers and the other prints odd numbers.
class MyThread extends Thread {
    @Override
    public void run() {
        for (int i = 1; i <= 20; i++) {
            if (i % 2 == 0) {
                System.out.println("EVEN No. :" + i);
            }
        }
    }
}

class Main {
    public static void main(String[] args) {
        System.out.println("Main Start...");

        MyThread th = new MyThread();
        th.start();

        for (int i = 1; i <= 20; i++) {
            if (i % 2 != 0) {
                System.out.println("ODD No. :" + i);
            }
        }

        System.out.println("Main End...");
    }
}